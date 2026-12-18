package com.govscheme.eligibility.service;

import com.govscheme.eligibility.dto.GroupOutcome;
import com.govscheme.eligibility.dto.RuleResult;
import com.govscheme.eligibility.dto.SchemeOutcome;
import com.govscheme.profile.dto.ProfileResponse;
import com.govscheme.scheme.entity.SchemeEligibilityRule;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * Decides whether a user's profile satisfies a scheme's rules.
 * Rules inside one logical group must ALL match (AND).
 * The scheme matches if ANY group matches (OR).
 */
public final class SchemeEvaluator {

    private SchemeEvaluator() {
    }

    public static SchemeOutcome evaluate(List<SchemeEligibilityRule> rules, ProfileResponse profile) {
        if (rules.isEmpty()) {
            return SchemeOutcome.match();
        }

        Set<String> missingFields = new LinkedHashSet<>();

        for (List<SchemeEligibilityRule> group : RuleGroupEvaluator.groupRules(rules).values()) {
            GroupOutcome outcome = RuleGroupEvaluator.evaluateGroup(group, profile);

            if (outcome.result() == RuleResult.MATCH) {
                return SchemeOutcome.match(outcome.matchedRules());
            }
            if (outcome.result() == RuleResult.MISSING_DATA) {
                missingFields.addAll(outcome.missingFields());
            }
        }

        return missingFields.isEmpty()
                ? SchemeOutcome.noMatch()
                : SchemeOutcome.missingData(List.copyOf(missingFields));
    }
}