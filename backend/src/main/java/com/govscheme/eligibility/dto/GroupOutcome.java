package com.govscheme.eligibility.dto;

import com.govscheme.scheme.entity.SchemeEligibilityRule;

import java.util.List;

/**
 * The outcome of checking one logical group of rules.
 *
 * @param result        MATCH, NO_MATCH or MISSING_DATA for the whole group
 * @param missingFields profile fields that were empty (only filled when result is MISSING_DATA)
 * @param matchedRules  the rules that were satisfied (only filled when result is MATCH)
 */
public record GroupOutcome(RuleResult result,
                           List<String> missingFields,
                           List<SchemeEligibilityRule> matchedRules) {

    public static GroupOutcome match(List<SchemeEligibilityRule> matchedRules) {
        return new GroupOutcome(RuleResult.MATCH, List.of(), List.copyOf(matchedRules));
    }

    public static GroupOutcome noMatch() {
        return new GroupOutcome(RuleResult.NO_MATCH, List.of(), List.of());
    }

    public static GroupOutcome missingData(List<String> missingFields) {
        return new GroupOutcome(RuleResult.MISSING_DATA, List.copyOf(missingFields), List.of());
    }
}