package com.govscheme.eligibility.dto;

import com.govscheme.scheme.entity.SchemeEligibilityRule;

import java.util.List;

/**
 * The eligibility result for one whole scheme.
 *
 * @param result        MATCH, NO_MATCH or MISSING_DATA
 * @param missingFields profile fields that are needed to decide (only filled when result is MISSING_DATA)
 * @param matchedRules  the rules that made the scheme match (only filled when result is MATCH)
 */
public record SchemeOutcome(RuleResult result,
                            List<String> missingFields,
                            List<SchemeEligibilityRule> matchedRules) {

    /** A match with no rule behind it, for example a scheme that has no conditions. */
    public static SchemeOutcome match() {
        return new SchemeOutcome(RuleResult.MATCH, List.of(), List.of());
    }

    public static SchemeOutcome match(List<SchemeEligibilityRule> matchedRules) {
        return new SchemeOutcome(RuleResult.MATCH, List.of(), List.copyOf(matchedRules));
    }

    public static SchemeOutcome noMatch() {
        return new SchemeOutcome(RuleResult.NO_MATCH, List.of(), List.of());
    }

    public static SchemeOutcome missingData(List<String> missingFields) {
        return new SchemeOutcome(RuleResult.MISSING_DATA, List.copyOf(missingFields), List.of());
    }

    public boolean isMatch() {
        return result == RuleResult.MATCH;
    }

    public boolean needsMoreInfo() {
        return result == RuleResult.MISSING_DATA;
    }
}