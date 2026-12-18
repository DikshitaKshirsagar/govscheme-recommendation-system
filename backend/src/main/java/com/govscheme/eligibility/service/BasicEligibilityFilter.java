package com.govscheme.eligibility.service;

import com.govscheme.eligibility.dto.RuleResult;
import com.govscheme.profile.dto.ProfileResponse;
import com.govscheme.scheme.entity.SchemeEligibilityRule;

import java.util.List;
import java.util.Set;

/**
 * Funnel step 2: a cheap check that only looks at the basic rules (age and category).
 * It never decides that a user IS eligible, it only removes schemes that clearly are not.
 */
public final class BasicEligibilityFilter {

    private static final Set<String> BASIC_FIELDS = Set.of("age", "category");

    private BasicEligibilityFilter() {
    }

    /**
     * Returns false only when every group of rules has a basic rule that clearly fails.
     * A group with no basic rule, or with missing basic data, cannot be ruled out yet.
     */
    public static boolean couldBeEligible(List<SchemeEligibilityRule> rules, ProfileResponse profile) {
        if (rules.isEmpty()) {
            return true;
        }

        for (List<SchemeEligibilityRule> group : RuleGroupEvaluator.groupRules(rules).values()) {
            List<SchemeEligibilityRule> basicRules = group.stream()
                    .filter(rule -> BASIC_FIELDS.contains(rule.getField()))
                    .toList();

            if (basicRules.isEmpty()) {
                return true;
            }
            if (RuleGroupEvaluator.evaluateGroup(basicRules, profile).result() != RuleResult.NO_MATCH) {
                return true;
            }
        }
        return false;
    }
}