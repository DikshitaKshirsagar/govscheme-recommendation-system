package com.govscheme.eligibility.service;

import com.govscheme.eligibility.dto.EligibleScheme;
import com.govscheme.eligibility.dto.EligibleSchemeResponse;
import com.govscheme.eligibility.dto.RuleResult;
import com.govscheme.eligibility.dto.SchemeOutcome;
import com.govscheme.profile.dto.ProfileResponse;
import com.govscheme.profile.service.ProfileService;
import com.govscheme.scheme.entity.Scheme;
import com.govscheme.scheme.entity.SchemeEligibilityRule;
import com.govscheme.scheme.entity.SchemeLocation;
import com.govscheme.scheme.repository.SchemeEligibilityRuleRepository;
import com.govscheme.scheme.repository.SchemeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class EligibilityService {

    private final SchemeRepository schemes;
    private final SchemeEligibilityRuleRepository ruleRepository;
    private final ProfileService profiles;

    public EligibilityService(SchemeRepository schemes,
                              SchemeEligibilityRuleRepository ruleRepository,
                              ProfileService profiles) {
        this.schemes = schemes;
        this.ruleRepository = ruleRepository;
        this.profiles = profiles;
    }

    /** Loads the user's saved profile, then finds the schemes the user may qualify for. */
    public List<EligibleSchemeResponse> findEligibleSchemes(Long userId) {
        return findEligibleSchemes(profiles.get(userId));
    }

    /** Finds the schemes that the given profile may qualify for. */
    public List<EligibleSchemeResponse> findEligibleSchemes(ProfileResponse profile) {
        return findEligibleSchemesWithDetails(profile).stream()
                .map(EligibleScheme::summary)
                .toList();
    }

    /** Same as above, but each scheme also carries its rules and locations (used for ranking). */
    public List<EligibleScheme> findEligibleSchemesWithDetails(ProfileResponse profile) {
        List<Scheme> publicSchemes = schemes.findAllPublicWithLocations();
        if (publicSchemes.isEmpty()) {
            return List.of();
        }

        List<Long> schemeIds = publicSchemes.stream().map(Scheme::getId).toList();
        Map<Long, List<SchemeEligibilityRule>> rulesByScheme = ruleRepository.findAllBySchemeIds(schemeIds)
                .stream()
                .collect(Collectors.groupingBy(rule -> rule.getScheme().getId()));

        return publicSchemes.stream()
                .map(scheme -> runFunnel(scheme, rulesByScheme.getOrDefault(scheme.getId(), List.of()), profile))
                .flatMap(Optional::stream)
                .toList();
    }

    private Optional<EligibleScheme> runFunnel(Scheme scheme,
                                               List<SchemeEligibilityRule> rules,
                                               ProfileResponse profile) {
        // Step 1: location filter
        SchemeOutcome location = LocationFilter.check(scheme.getLocations(), profile);
        if (location.result() == RuleResult.NO_MATCH) {
            return Optional.empty();
        }

        // Step 2: basic eligibility (age and category only)
        if (!BasicEligibilityFilter.couldBeEligible(rules, profile)) {
            return Optional.empty();
        }

        // Step 3: detailed eligibility (all rules, including missing-data detection)
        SchemeOutcome detailed = SchemeEvaluator.evaluate(rules, profile);
        if (detailed.result() == RuleResult.NO_MATCH) {
            return Optional.empty();
        }

        Set<String> missingFields = new LinkedHashSet<>(location.missingFields());
        missingFields.addAll(detailed.missingFields());
        boolean needsMoreInfo = !missingFields.isEmpty();

        List<String> matchReasons = needsMoreInfo
                ? List.of()
                : MatchReasonBuilder.build(detailed.matchedRules(), profile);

        EligibleSchemeResponse summary = new EligibleSchemeResponse(
                scheme.getId(),
                scheme.getName(),
                scheme.getDescription(),
                scheme.getCategory(),
                scheme.getStatus(),
                scheme.getApplicationDeadline(),
                needsMoreInfo,
                List.copyOf(missingFields),
                matchReasons);

        return Optional.of(new EligibleScheme(
                summary,
                rules.stream()
                        .map(r -> new EligibleScheme.Rule(
                                r.getField(), r.getOperator(), r.getValue(), r.getLogicalGroup()))
                        .toList(),
                scheme.getLocations().stream()
                        .map(SchemeLocation::getStateId)
                        .filter(Objects::nonNull)
                        .distinct()
                        .toList(),
                scheme.getLocations().stream()
                        .map(SchemeLocation::getDistrictId)
                        .filter(Objects::nonNull)
                        .distinct()
                        .toList()));
    }
}