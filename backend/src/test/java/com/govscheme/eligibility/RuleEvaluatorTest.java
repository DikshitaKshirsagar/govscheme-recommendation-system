package com.govscheme.eligibility;

import com.govscheme.eligibility.dto.RuleResult;
import com.govscheme.eligibility.service.RuleEvaluator;
import com.govscheme.profile.dto.ProfileRequest;
import com.govscheme.profile.dto.ProfileResponse;
import com.govscheme.profile.entity.UserType;
import com.govscheme.scheme.entity.SchemeEligibilityRule;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

class RuleEvaluatorTest {

    // ---------- operator >= ----------

    @Test
    void givenAgeEqualsTheMinimum_whenGreaterOrEqualIsChecked_thenRuleMatches() {
        SchemeEligibilityRule rule = rule("age", ">=", "18");

        assertThat(RuleEvaluator.evaluate(rule, profile(18, "GENERAL", null))).isEqualTo(RuleResult.MATCH);
    }

    @Test
    void givenAgeIsBelowTheMinimum_whenGreaterOrEqualIsChecked_thenRuleDoesNotMatch() {
        SchemeEligibilityRule rule = rule("age", ">=", "18");

        assertThat(RuleEvaluator.evaluate(rule, profile(17, "GENERAL", null))).isEqualTo(RuleResult.NO_MATCH);
    }

    // ---------- operator <= ----------

    @Test
    void givenIncomeEqualsTheLimit_whenLessOrEqualIsChecked_thenRuleMatches() {
        SchemeEligibilityRule rule = rule("annualIncome", "<=", "250000");

        assertThat(RuleEvaluator.evaluate(rule, profile(20, "GENERAL", new BigDecimal("250000"))))
                .isEqualTo(RuleResult.MATCH);
    }

    @Test
    void givenIncomeIsJustAboveTheLimit_whenLessOrEqualIsChecked_thenRuleDoesNotMatch() {
        SchemeEligibilityRule rule = rule("annualIncome", "<=", "250000");

        assertThat(RuleEvaluator.evaluate(rule, profile(20, "GENERAL", new BigDecimal("250000.01"))))
                .isEqualTo(RuleResult.NO_MATCH);
    }

    // ---------- operator = ----------

    @Test
    void givenTextIsTheSameIgnoringCase_whenEqualsIsChecked_thenRuleMatches() {
        SchemeEligibilityRule rule = rule("userType", "=", "student");

        assertThat(RuleEvaluator.evaluate(rule, profile(20, "GENERAL", null))).isEqualTo(RuleResult.MATCH);
    }

    @Test
    void givenTextIsDifferent_whenEqualsIsChecked_thenRuleDoesNotMatch() {
        SchemeEligibilityRule rule = rule("userType", "=", "FARMER");

        assertThat(RuleEvaluator.evaluate(rule, profile(20, "GENERAL", null))).isEqualTo(RuleResult.NO_MATCH);
    }

    @Test
    void givenNumbersAreEqual_whenEqualsIsChecked_thenRuleMatches() {
        SchemeEligibilityRule rule = rule("age", "=", "20");

        assertThat(RuleEvaluator.evaluate(rule, profile(20, "GENERAL", null))).isEqualTo(RuleResult.MATCH);
    }

    @Test
    void givenNumbersAreDifferent_whenEqualsIsChecked_thenRuleDoesNotMatch() {
        SchemeEligibilityRule rule = rule("age", "=", "20");

        assertThat(RuleEvaluator.evaluate(rule, profile(21, "GENERAL", null))).isEqualTo(RuleResult.NO_MATCH);
    }

    // ---------- operator IN ----------

    @Test
    void givenValueIsInTheList_whenInIsChecked_thenRuleMatches() {
        SchemeEligibilityRule rule = rule("category", "IN", "SC, ST ,obc");

        assertThat(RuleEvaluator.evaluate(rule, profile(20, "OBC", null))).isEqualTo(RuleResult.MATCH);
    }

    @Test
    void givenValueIsNotInTheList_whenInIsChecked_thenRuleDoesNotMatch() {
        SchemeEligibilityRule rule = rule("category", "IN", "SC,ST,OBC");

        assertThat(RuleEvaluator.evaluate(rule, profile(20, "GENERAL", null))).isEqualTo(RuleResult.NO_MATCH);
    }

    // ---------- missing data ----------

    @Test
    void givenProfileHasNoAge_whenAgeRuleIsChecked_thenResultIsMissingData() {
        SchemeEligibilityRule rule = rule("age", ">=", "18");

        assertThat(RuleEvaluator.evaluate(rule, profile(null, "GENERAL", null)))
                .isEqualTo(RuleResult.MISSING_DATA);
    }

    @Test
    void givenProfileHasNoIncomeSection_whenIncomeRuleIsChecked_thenResultIsMissingData() {
        SchemeEligibilityRule rule = rule("annualIncome", "<=", "250000");

        assertThat(RuleEvaluator.evaluate(rule, profile(20, "GENERAL", null)))
                .isEqualTo(RuleResult.MISSING_DATA);
    }

    // ---------- broken rules must never match ----------

    @Test
    void givenRuleUsesAnUnknownField_whenChecked_thenRuleDoesNotMatch() {
        SchemeEligibilityRule rule = rule("shoeSize", "=", "9");

        assertThat(RuleEvaluator.evaluate(rule, profile(20, "GENERAL", null))).isEqualTo(RuleResult.NO_MATCH);
    }

    @Test
    void givenRuleUsesAnUnknownOperator_whenChecked_thenRuleDoesNotMatch() {
        SchemeEligibilityRule rule = rule("age", ">", "18");

        assertThat(RuleEvaluator.evaluate(rule, profile(20, "GENERAL", null))).isEqualTo(RuleResult.NO_MATCH);
    }

    @Test
    void givenNumberOperatorIsUsedOnATextField_whenChecked_thenRuleDoesNotMatch() {
        SchemeEligibilityRule rule = rule("category", ">=", "18");

        assertThat(RuleEvaluator.evaluate(rule, profile(20, "GENERAL", null))).isEqualTo(RuleResult.NO_MATCH);
    }

    @Test
    void givenRuleValueIsNotANumber_whenNumberOperatorIsChecked_thenRuleDoesNotMatch() {
        SchemeEligibilityRule rule = rule("age", ">=", "eighteen");

        assertThat(RuleEvaluator.evaluate(rule, profile(20, "GENERAL", null))).isEqualTo(RuleResult.NO_MATCH);
    }

    // ---------- helpers ----------

    private static SchemeEligibilityRule rule(String field, String operator, String value) {
        SchemeEligibilityRule rule = new SchemeEligibilityRule();
        rule.setField(field);
        rule.setOperator(operator);
        rule.setValue(value);
        rule.setLogicalGroup(1);
        return rule;
    }

    private static ProfileResponse profile(Integer age, String category, BigDecimal annualIncome) {
        return new ProfileResponse(
                UserType.STUDENT, age, category,
                null, null, null, null,
                null, null,
                annualIncome == null ? null : new ProfileRequest.Income(annualIncome),
                null);
    }
}