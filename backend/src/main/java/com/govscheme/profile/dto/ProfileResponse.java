package com.govscheme.profile.dto;

import com.govscheme.profile.entity.UserType;

public record ProfileResponse(
        UserType userType,
        Integer age,
        String category,
        Long stateId,
        Long districtId,
        Long talukaId,
        Long localityId,
        ProfileRequest.Education education,
        ProfileRequest.Occupation occupation,
        ProfileRequest.Income income,
        ProfileRequest.Family family) {
}