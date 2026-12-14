package com.govscheme.profile.dto;

import com.govscheme.profile.entity.UserType;
import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record ProfileRequest(
        @NotNull UserType userType,
        @Min(0) @Max(120) Integer age,
        @Size(max = 30) String category,
        @Positive Long stateId,
        @Positive Long districtId,
        @Positive Long talukaId,
        @Positive Long localityId,
        @Valid Education education,
        @Valid Occupation occupation,
        @Valid Income income,
        @Valid Family family) {

    public record Education(
            @Size(max = 50) String educationLevel,
            @Size(max = 100) String course) {
    }

    public record Occupation(
            @Size(max = 100) String occupation,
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