package com.govscheme.eligibility.service;

import com.govscheme.eligibility.dto.GroupOutcome;
import com.govscheme.eligibility.dto.RuleResult;
import com.govscheme.profile.dto.ProfileResponse;
import com.govscheme.scheme.entity.SchemeEligibilityRule;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.stream.Collectors;

/** Groups a scheme's rules by logical_group and checks that ALL rules in a group match. */
public final class RuleGroupEvaluator {

    private RuleGroupEvaluator() {
    }

    /** Splits the rules into their logical groups, in group-number order. */
    public static SortedMap<Integer, List<SchemeEligibilityRule>> groupRules(List<SchemeEligibilityRule> rules) {
        return rules.stream().collect(Collectors.groupingBy(
                SchemeEligibilityRule::getLogicalGroup,
                TreeMap::new,
                Collectors.toList()));
    }

    /**
     * Checks one group (AND):
     * - any rule is NO_MATCH           -> the group is NO_MATCH
     * - otherwise, any is MISSING_DATA -> the group is MISSING_DATA (with the missing field names)
     * - otherwise                      -> MATCH (with the rules that matched)
     */
    public static GroupOutcome evaluateGroup(List<SchemeEligibilityRule> groupRules, ProfileResponse profile) {
        Set<String> missingFields = new LinkedHashSet<>();

        for (SchemeEligibilityRule rule : groupRules) {
            RuleResult result = RuleEvaluator.evaluate(rule, profile);
            if (result == RuleResult.NO_MATCH) {
                return GroupOutcome.noMatch();
            }
            if (result == RuleResult.MISSING_DATA) {
                missingFields.add(rule.getField());
            }
        }

        return missingFields.isEmpty()
                ? GroupOutcome.match(groupRules)
                : GroupOutcome.missingData(List.copyOf(missingFields));
    }
}