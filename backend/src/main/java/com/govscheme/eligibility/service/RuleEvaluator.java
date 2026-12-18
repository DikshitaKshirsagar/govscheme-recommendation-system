package com.govscheme.eligibility.service;

import com.govscheme.eligibility.dto.RuleResult;
import com.govscheme.profile.dto.ProfileResponse;
import com.govscheme.scheme.entity.SchemeEligibilityRule;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.util.function.IntPredicate;

/** Checks a single eligibility rule against a user's profile. */
public final class RuleEvaluator {

    private static final Logger log = LoggerFactory.getLogger(RuleEvaluator.class);

    private RuleEvaluator() {
    }

    public static RuleResult evaluate(SchemeEligibilityRule rule, ProfileResponse profile) {
        if (!ProfileFields.isKnown(rule.getField())) {
            return invalid(rule, "unknown field");
        }

        Object actual = ProfileFields.valueOf(rule.getField(), profile);
        if (actual == null) {
            return RuleResult.MISSING_DATA;
        }

        String expected = rule.getValue();
        return switch (rule.getOperator()) {
            case ">=" -> evaluateGte(rule, actual, expected);
            case "<=" -> evaluateLte(rule, actual, expected);
            case "=" -> evaluateEquals(rule, actual, expected);
            case "IN" -> evaluateIn(rule, actual, expected);
            default -> invalid(rule, "unknown operator");
        };
    }

    private static RuleResult evaluateGte(SchemeEligibilityRule rule, Object actual, String expected) {
        return compareNumbers(rule, actual, expected, comparison -> comparison >= 0);
    }

    private static RuleResult evaluateLte(SchemeEligibilityRule rule, Object actual, String expected) {
        return compareNumbers(rule, actual, expected, comparison -> comparison <= 0);
    }

    private static RuleResult evaluateEquals(SchemeEligibilityRule rule, Object actual, String expected) {
        if (actual instanceof Number) {
            return compareNumbers(rule, actual, expected, comparison -> comparison == 0);
        }
        boolean same = actual.toString().trim().equalsIgnoreCase(expected.trim());
        return same ? RuleResult.MATCH : RuleResult.NO_MATCH;
    }

    private static RuleResult evaluateIn(SchemeEligibilityRule rule, Object actual, String expected) {
        for (String option : expected.split(",")) {
            if (option.isBlank()) {
                continue;
            }
            if (evaluateEquals(rule, actual, option) == RuleResult.MATCH) {
                return RuleResult.MATCH;
            }
        }
        return RuleResult.NO_MATCH;
    }

    private static RuleResult compareNumbers(SchemeEligibilityRule rule, Object actual,
                                             String expected, IntPredicate test) {
        if (!(actual instanceof Number)) {
            return invalid(rule, "operator needs a number field");
        }
        BigDecimal expectedNumber = parseNumber(expected);
        if (expectedNumber == null) {
            return invalid(rule, "rule value is not a number");
        }
        BigDecimal actualNumber = new BigDecimal(actual.toString());
        return test.test(actualNumber.compareTo(expectedNumber)) ? RuleResult.MATCH : RuleResult.NO_MATCH;
    }

    private static BigDecimal parseNumber(String text) {
        try {
            return new BigDecimal(text.trim());
        } catch (NumberFormatException ex) {
            return null;
        }
    }

    private static RuleResult invalid(SchemeEligibilityRule rule, String reason) {
        log.warn("Ignoring invalid eligibility rule id={} (field='{}', operator='{}', value='{}'): {}",
                rule.getId(), rule.getField(), rule.getOperator(), rule.getValue(), reason);
        return RuleResult.NO_MATCH;
    }
}