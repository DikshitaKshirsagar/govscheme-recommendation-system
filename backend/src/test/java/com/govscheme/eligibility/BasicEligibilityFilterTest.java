package com.govscheme.eligibility;

import com.govscheme.eligibility.service.BasicEligibilityFilter;
import com.govscheme.profile.dto.ProfileResponse;
import com.govscheme.profile.entity.UserType;
import com.govscheme.scheme.entity.SchemeEligibilityRule;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class BasicEligibilityFilterTest {

    @Test
    void givenSchemeHasNoRules_whenChecked_thenItCouldBeEligible() {
        assertThat(BasicEligibilityFilter.couldBeEligible(List.of(), profile(25, "GENERAL"))).isTrue();
    }

    @Test
    void givenAgeRuleFails_whenChecked_thenSchemeIsRemoved() {
        List<SchemeEligibilityRule> rules = List.of(rule("age", ">=", "60", 1));

        assertThat(BasicEligibilityFilter.couldBeEligible(rules, profile(25, "GENERAL"))).isFalse();
    }

    @Test
    void givenAgeRulePasses_whenChecked_thenSchemeStaysInTheFunnel() {
        List<SchemeEligibilityRule> rules = List.of(rule("age", ">=", "60", 1));

        assertThat(BasicEligibilityFilter.couldBeEligible(rules, profile(65, "GENERAL"))).isTrue();
    }

    @Test
    void givenAgeIsMissing_whenChecked_thenSchemeStaysInTheFunnel() {
        List<SchemeEligibilityRule> rules = List.of(rule("age", ">=", "60", 1));

        assertThat(BasicEligibilityFilter.couldBeEligible(rules, profile(null, "GENERAL"))).isTrue();
    }

    @Test
    void givenOnlyNonBasicRules_whenChecked_thenSchemeStaysInTheFunnel() {
        List<SchemeEligibilityRule> rules = List.of(rule("annualIncome", "<=", "250000", 1));

        assertThat(BasicEligibilityFilter.couldBeEligible(rules, profile(25, "GENERAL"))).isTrue();
    }

    @Test
    void givenEveryGroupHasAFailingBasicRule_whenChecked_thenSchemeIsRemoved() {
        List<SchemeEligibilityRule> rules = List.of(
                rule("age", ">=", "60", 1),
                rule("category", "IN", "SC,ST", 2));

        assertThat(BasicEligibilityFilter.couldBeEligible(rules, profile(25, "GENERAL"))).isFalse();
    }

    @Test
    void givenOneGroupHasNoBasicRule_whenChecked_thenSchemeStaysInTheFunnel() {
        List<SchemeEligibilityRule> rules = List.of(
                rule("age", ">=", "60", 1),
                rule("annualIncome", "<=", "250000", 2));

        assertThat(BasicEligibilityFilter.couldBeEligible(rules, profile(25, "GENERAL"))).isTrue();
    }

    private static SchemeEligibilityRule rule(String field, String operator, String value, int group) {
        SchemeEligibilityRule rule = new SchemeEligibilityRule();
        rule.setField(field);
        rule.setOperator(operator);
        rule.setValue(value);
        rule.setLogicalGroup(group);
        return rule;
    }

    private static ProfileResponse profile(Integer age, String category) {
        return new ProfileResponse(
                UserType.OTHER, age, category,
                null, null, null, null,
                null, null, null, null);
    }
}