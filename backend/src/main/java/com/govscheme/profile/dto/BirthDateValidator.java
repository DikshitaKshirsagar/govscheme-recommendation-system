package com.govscheme.profile.dto;

import com.govscheme.profile.service.AgeCalculator;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.time.LocalDate;

public class BirthDateValidator implements ConstraintValidator<ValidBirthDate, LocalDate> {

    @Override
    public boolean isValid(LocalDate dateOfBirth, ConstraintValidatorContext context) {
        if (dateOfBirth == null) {
            return true; // the field is optional
        }
        LocalDate today = AgeCalculator.today();
        return !dateOfBirth.isAfter(today)
                && !dateOfBirth.isBefore(today.minusYears(ProfileValues.MAX_AGE_YEARS));
    }
}