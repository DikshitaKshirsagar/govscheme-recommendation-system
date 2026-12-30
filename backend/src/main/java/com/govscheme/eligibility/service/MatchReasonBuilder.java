package com.govscheme.eligibility.service;

import com.govscheme.profile.dto.ProfileResponse;
import com.govscheme.scheme.entity.SchemeEligibilityRule;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** Turns the rules a user satisfied into short, plain-language reasons. */
public final class MatchReasonBuilder {

    private static final Map<String, String> LABELS = Map.ofEntries(
            Map.entry("userType", "User type"),
            Map.entry("age", "Age"),
            Map.entry("gender", "Gender"),
            Map.entry("category", "Category"),
            Map.entry("maritalStatus", "Marital status"),
            Map.entry("residenceArea", "Area of residence"),
            Map.entry("rationCardType", "Ration card"),
            Map.entry("disabilityPercentage", "Disability percentage"),
            Map.entry("belongsToMinority", "Minority community"),
            Map.entry("stateId", "State"),
            Map.entry("districtId", "District"),
            Map.entry("talukaId", "Taluka"),
            Map.entry("localityId", "Locality"),
            Map.entry("educationLevel", "Education level"),
            Map.entry("course", "Course"),
            Map.entry("occupation", "Occupation"),
            Map.entry("landHoldingAcres", "Land holding (acres)"),
            Map.entry("annualIncome", "Annual income"),
            Map.entry("familySize", "Family size"));

    /** Location values are database ids, which mean nothing to a user. */
    private static final Set<String> LOCATION_FIELDS = Set.of("stateId", "districtId", "talukaId", "localityId");

    private MatchReasonBuilder() {
    }

    public static List<String> build(List<SchemeEligibilityRule> matchedRules, ProfileResponse profile) {
        return matchedRules.stream()
                .map(rule -> reasonFor(rule, profile))
                .distinct()
                .toList();
    }

    private static String reasonFor(SchemeEligibilityRule rule, ProfileResponse profile) {
        String field = rule.getField();
        String label = LABELS.getOrDefault(field, field);

        if (LOCATION_FIELDS.contains(field)) {
            return label + ": your location is covered by this scheme";
        }

        String actual = display(ProfileFields.valueOf(field, profile));
        String expected = rule.getValue().trim();

        return switch (rule.getOperator()) {
            case ">=" -> label + ": " + actual + " meets the minimum of " + expected;
            case "<=" -> label + ": " + actual + " is within the limit of " + expected;
            case "IN" -> label + ": " + actual + " is one of the accepted values ("
                    + expected.replace(",", ", ") + ")";
            default -> label + ": " + actual + " matches the requirement";
        };
    }

    private static String display(Object value) {
        if (value instanceof BigDecimal decimal) {
            return decimal.stripTrailingZeros().toPlainString();
        }
        if (value instanceof Enum<?> enumValue) {
            return enumValue.name();
        }
        return String.valueOf(value);
    }
}