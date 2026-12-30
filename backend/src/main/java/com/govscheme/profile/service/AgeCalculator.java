
package com.govscheme.profile.service;

import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;

/** Computes ages from dates of birth. The only place in the backend that does this. */
public final class AgeCalculator {

    /** All "today" decisions use Indian time, whatever time zone the server runs in. */
    public static final ZoneId INDIA = ZoneId.of("Asia/Kolkata");

    private AgeCalculator() {
    }

    public static LocalDate today() {
        return LocalDate.now(INDIA);
    }

    /** Age in completed years on the given day, or null if the date of birth is unknown or in the future. */
    public static Integer ageOn(LocalDate dateOfBirth, LocalDate day) {
        if (dateOfBirth == null || dateOfBirth.isAfter(day)) {
            return null;
        }
        return Period.between(dateOfBirth, day).getYears();
    }

    public static Integer currentAge(LocalDate dateOfBirth) {
        return ageOn(dateOfBirth, today());
    }
}