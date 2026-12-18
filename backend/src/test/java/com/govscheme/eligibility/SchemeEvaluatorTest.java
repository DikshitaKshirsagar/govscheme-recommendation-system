package com.govscheme.eligibility;

import com.govscheme.eligibility.dto.RuleResult;
import com.govscheme.eligibility.dto.SchemeOutcome;
import com.govscheme.eligibility.service.SchemeEvaluator;
import com.govscheme.profile.dto.ProfileRequest;
import com.govscheme.profile.dto.ProfileResponse;
import com.govscheme.profile.entity.UserType;
import com.govscheme.scheme.entity.SchemeEligibilityRule;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class SchemeEvaluatorTest {

    // Single group (all rules must match): student, age >= 18, income <= 250000
    private final List<SchemeEligibilityRule> studentRules = List.of(
            rule("userType", "=", "STUDENT", 1),
            rule("age", ">=", "18", 1),
            rule("annualIncome", "<=", "250000", 1));

    @Test
    void givenAllRulesInTheGroupMatch_whenEvaluated_thenSchemeMatches() {
        ProfileResponse profile = studentProfile(20, new BigDecimal("200000"));

        SchemeOutcome outcome = SchemeEvaluator.evaluate(studentRules, profile);

        assertThat(outcome.result()).isEqualTo(RuleResult.MATCH);
        assertThat(outcome.missingFields()).isEmpty();
    }

    @Test
    void givenOneRuleFails_whenEvaluated_thenSchemeDoesNotMatch() {
        ProfileResponse profile = studentProfile(20, new BigDecimal("300000"));

        SchemeOutcome outcome = SchemeEvaluator.evaluate(studentRules, profile);

        assertThat(outcome.result()).isEqualTo(RuleResult.NO_MATCH);
    }

    @Test
    void givenNothingFailsButDataIsMissing_whenEvaluated_thenSchemeNeedsMoreInfo() {
        ProfileResponse profile = studentProfile(20, null);

        SchemeOutcome outcome = SchemeEvaluator.evaluate(studentRules, profile);

        assertThat(outcome.result()).isEqualTo(RuleResult.MISSING_DATA);
        assertThat(outcome.missingFields()).containsExactly("annualIncome");
    }

    @Test
    void givenOneRuleFailsAndAnotherDataIsMissing_whenEvaluated_thenFailureWins() {
        ProfileResponse profile = studentProfile(16, null);

        SchemeOutcome outcome = SchemeEvaluator.evaluate(studentRules, profile);

        assertThat(outcome.result()).isEqualTo(RuleResult.NO_MATCH);
    }

    @Test
    void givenSchemeHasNoRules_whenEvaluated_thenSchemeMatches() {
        ProfileResponse profile = studentProfile(20, new BigDecimal("200000"));

        SchemeOutcome outcome = SchemeEvaluator.evaluate(List.of(), profile);

        assertThat(outcome.result()).isEqualTo(RuleResult.MATCH);
    }

    private static SchemeEligibilityRule rule(String field, String operator, String value, int group) {
        SchemeEligibilityRule rule = new SchemeEligibilityRule();
        rule.setField(field);
        rule.setOperator(operator);
        rule.setValue(value);
        rule.setLogicalGroup(group);
        return rule;
    }

    private static ProfileResponse studentProfile(Integer age, BigDecimal annualIncome) {
        return new ProfileResponse(
                UserType.STUDENT, age, "GENERAL",
                null, null, null, null,
                null, null,
                annualIncome == null ? null : new ProfileRequest.Income(annualIncome),
                null);
    }
}