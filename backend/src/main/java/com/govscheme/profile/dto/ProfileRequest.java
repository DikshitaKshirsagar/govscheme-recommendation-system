package com.govscheme.profile.dto;

import com.govscheme.profile.entity.UserType;
import com.govscheme.profile.service.AgeCalculator;
import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * What a user sends to save a profile. Every field except userType is optional.
 * The allowed values are listed in docs/profile-fields-v2.md.
 * The age is not accepted: it is computed from dateOfBirth.
 */
public record ProfileRequest(
        @NotNull UserType userType,
        @ValidBirthDate LocalDate dateOfBirth,
        @Pattern(regexp = ProfileValues.GENDER) String gender,
        @Pattern(regexp = ProfileValues.CATEGORY) String category,
        @Pattern(regexp = ProfileValues.MARITAL_STATUS) String maritalStatus,
        @Pattern(regexp = ProfileValues.RESIDENCE_AREA) String residenceArea,
        @Pattern(regexp = ProfileValues.RATION_CARD_TYPE) String rationCardType,
        @Min(0) @Max(100) Integer disabilityPercentage,
        @Pattern(regexp = ProfileValues.YES_NO) String belongsToMinority,
        @Positive Long stateId,
        @Positive Long districtId,
        @Positive Long talukaId,
        @Positive Long localityId,
        @Valid Education education,
        @Valid Occupation occupation,
        @Valid Income income,
        @Valid Family family) {

    /**
     * Convenience for callers that only know an age (mainly tests): the date of birth is set
     * so that the person is exactly that age today.
     */
    public ProfileRequest(UserType userType, Integer age, String category,
                          Long stateId, Long districtId, Long talukaId, Long localityId,
                          Education education, Occupation occupation, Income income, Family family) {
        this(userType,
                age == null ? null : AgeCalculator.today().minusYears(age),
                null, category, null, null, null, null, null,
                stateId, districtId, talukaId, localityId,
                education, occupation, income, family);
    }

    public record Education(
            @Pattern(regexp = ProfileValues.EDUCATION_LEVEL) String educationLevel,
            @Size(max = 100) String course) {
    }

    public record Occupation(
            @Pattern(regexp = ProfileValues.OCCUPATION) String occupation,
            @DecimalMin("0.00") @Digits(integer = 8, fraction = 2) BigDecimal landHoldingAcres) {
    }

    public record Income(
            @DecimalMin("0.00") @DecimalMax("999999999999.99")
            @Digits(integer = 12, fraction = 2) BigDecimal annualIncome) {
    }

    public record Family(
            @Min(1) @Max(50) Integer familySize) {
    }
}