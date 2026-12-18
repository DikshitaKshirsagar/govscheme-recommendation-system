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

class SchemeEvaluatorOrGroupTest {

    // Group 1: farmer with land <= 5 acres
    // Group 2: farmer in category SC or ST
    // The scheme matches if group 1 OR group 2 matches.
    private final List<SchemeEligibilityRule> farmerRules = List.of(
            rule("userType", "=", "FARMER", 1),
            rule("landHoldingAcres", "<=", "5", 1),
            rule("userType", "=", "FARMER", 2),
            rule("category", "IN", "SC,ST", 2));

    @Test
    void givenOnlyGroupOneMatches_whenEvaluated_thenSchemeMatches() {
        ProfileResponse profile = farmer(new BigDecimal("3"), "GENERAL");

        SchemeOutcome outcome = SchemeEvaluator.evaluate(farmerRules, profile);

        assertThat(outcome.result()).isEqualTo(RuleResult.MATCH);
    }

    @Test
    void givenOnlyGroupTwoMatches_whenEvaluated_thenSchemeMatches() {
        ProfileResponse profile = farmer(new BigDecimal("20"), "SC");

        SchemeOutcome outcome = SchemeEvaluator.evaluate(farmerRules, profile);

        assertThat(outcome.result()).isEqualTo(RuleResult.MATCH);
    }

    @Test
    void givenBothGroupsFail_whenEvaluated_thenSchemeDoesNotMatch() {
        ProfileResponse profile = farmer(new BigDecimal("20"), "GENERAL");

        SchemeOutcome outcome = SchemeEvaluator.evaluate(farmerRules, profile);

        assertThat(outcome.result()).isEqualTo(RuleResult.NO_MATCH);
    }

    @Test
    void givenOneGroupFailsAndTheOtherLacksData_whenEvaluated_thenSchemeNeedsMoreInfo() {
        ProfileResponse profile = farmer(null, "GENERAL");

        SchemeOutcome outcome = SchemeEvaluator.evaluate(farmerRules, profile);

        assertThat(outcome.result()).isEqualTo(RuleResult.MISSING_DATA);
        assertThat(outcome.missingFields()).containsExactly("landHoldingAcres");
    }

    @Test
    void givenOneGroupMatchesAndTheOtherLacksData_whenEvaluated_thenSchemeMatches() {
        ProfileResponse profile = farmer(null, "SC");

        SchemeOutcome outcome = SchemeEvaluator.evaluate(farmerRules, profile);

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

    private static ProfileResponse farmer(BigDecimal landHoldingAcres, String category) {
        return new ProfileResponse(
                UserType.FARMER, 40, category,
                null, null, null, null,
                null,
                landHoldingAcres == null ? null : new ProfileRequest.Occupation("Farming", landHoldingAcres),
                null, null);
    }
}