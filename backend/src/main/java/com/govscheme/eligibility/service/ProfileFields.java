package com.govscheme.eligibility.service;

import com.govscheme.profile.dto.ProfileResponse;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;

/**
 * Maps each valid rule field name to the matching value in the user's profile.
 * The list of names is documented in docs/profile-fields-v2.md and docs/eligibility-rule-fields.md.
 */
public final class ProfileFields {

    private static final Map<String, Function<ProfileResponse, Object>> FIELDS = new LinkedHashMap<>();

    static {
        FIELDS.put("userType", ProfileResponse::userType);
        FIELDS.put("age", ProfileResponse::age);
        FIELDS.put("gender", ProfileResponse::gender);
        FIELDS.put("category", ProfileResponse::category);
        FIELDS.put("maritalStatus", ProfileResponse::maritalStatus);
        FIELDS.put("residenceArea", ProfileResponse::residenceArea);
        FIELDS.put("rationCardType", ProfileResponse::rationCardType);
        FIELDS.put("disabilityPercentage", ProfileResponse::disabilityPercentage);
        FIELDS.put("belongsToMinority", ProfileResponse::belongsToMinority);

        FIELDS.put("stateId", ProfileResponse::stateId);
        FIELDS.put("districtId", ProfileResponse::districtId);
        FIELDS.put("talukaId", ProfileResponse::talukaId);
        FIELDS.put("localityId", ProfileResponse::localityId);

        FIELDS.put("educationLevel", p -> p.education() == null ? null : p.education().educationLevel());
        FIELDS.put("course", p -> p.education() == null ? null : p.education().course());

        FIELDS.put("occupation", p -> p.occupation() == null ? null : p.occupation().occupation());
        FIELDS.put("landHoldingAcres", p -> p.occupation() == null ? null : p.occupation().landHoldingAcres());

        FIELDS.put("annualIncome", p -> p.income() == null ? null : p.income().annualIncome());

        FIELDS.put("familySize", p -> p.family() == null ? null : p.family().familySize());
    }

    private ProfileFields() {
    }

    public static boolean isKnown(String field) {
        return FIELDS.containsKey(field);
    }

    public static Set<String> names() {
        return Collections.unmodifiableSet(FIELDS.keySet());
    }

    /** Returns the profile's value for the field, or null if the profile has no value for it. */
    public static Object valueOf(String field, ProfileResponse profile) {
        Function<ProfileResponse, Object> reader = FIELDS.get(field);
        return reader == null ? null : reader.apply(profile);
    }
}