package com.govscheme.profile.dto;

import com.govscheme.profile.entity.UserType;

import java.time.LocalDate;

/**
 * What the API sends back for a profile. The age is computed from dateOfBirth and is never stored.
 * The meaning of each field is in docs/profile-fields-v2.md.
 */
public record ProfileResponse(
        UserType userType,
        Integer age,
        LocalDate dateOfBirth,
        String gender,
        String category,
        String maritalStatus,
        String residenceArea,
        String rationCardType,
        Integer disabilityPercentage,
        String belongsToMinority,
        Long stateId,
        Long districtId,
        Long talukaId,
        Long localityId,
        ProfileRequest.Education education,
        ProfileRequest.Occupation occupation,
        ProfileRequest.Income income,
        ProfileRequest.Family family) {

    /** Convenience for callers that only know an age (mainly tests). The new fields are left empty. */
    public ProfileResponse(UserType userType, Integer age, String category,
                           Long stateId, Long districtId, Long talukaId, Long localityId,
                           ProfileRequest.Education education,
                           ProfileRequest.Occupation occupation,
                           ProfileRequest.Income income,
                           ProfileRequest.Family family) {
        this(userType, age, null, null, category, null, null, null, null, null,
                stateId, districtId, talukaId, localityId,
                education, occupation, income, family);
    }
}