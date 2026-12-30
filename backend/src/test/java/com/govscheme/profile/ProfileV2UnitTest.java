package com.govscheme.profile;

import com.govscheme.profile.dto.BirthDateValidator;
import com.govscheme.profile.service.AgeCalculator;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

class ProfileV2UnitTest {

    private static final LocalDate BORN = LocalDate.of(2000, 6, 15);

    private final BirthDateValidator validator = new BirthDateValidator();

    // ---------- age ----------

    @Test
    void givenBirthdayHasNotComeYet_whenAgeIsComputed_thenItIsOneYearLess() {
        assertThat(AgeCalculator.ageOn(BORN, LocalDate.of(2026, 6, 14))).isEqualTo(25);
    }

    @Test
    void givenTodayIsTheBirthday_whenAgeIsComputed_thenTheNewAgeCounts() {
        assertThat(AgeCalculator.ageOn(BORN, LocalDate.of(2026, 6, 15))).isEqualTo(26);
    }

    @Test
    void givenBirthdayHasPassed_whenAgeIsComputed_thenTheNewAgeCounts() {
        assertThat(AgeCalculator.ageOn(BORN, LocalDate.of(2026, 6, 16))).isEqualTo(26);
    }

    @Test
    void givenNoDateOfBirth_whenAgeIsComputed_thenAgeIsUnknown() {
        assertThat(AgeCalculator.ageOn(null, LocalDate.of(2026, 6, 15))).isNull();
    }

    @Test
    void givenDateOfBirthInTheFuture_whenAgeIsComputed_thenAgeIsUnknown() {
        assertThat(AgeCalculator.ageOn(LocalDate.of(2030, 1, 1), LocalDate.of(2026, 6, 15))).isNull();
    }

    // ---------- date of birth validation ----------

    @Test
    void givenNoDateOfBirth_whenValidated_thenItIsAccepted() {
        assertThat(validator.isValid(null, null)).isTrue();
    }

    @Test
    void givenBornToday_whenValidated_thenItIsAccepted() {
        assertThat(validator.isValid(AgeCalculator.today(), null)).isTrue();
    }

    @Test
    void givenBornTomorrow_whenValidated_thenItIsRejected() {
        assertThat(validator.isValid(AgeCalculator.today().plusDays(1), null)).isFalse();
    }

    @Test
    void givenExactly120YearsOld_whenValidated_thenItIsAccepted() {
        assertThat(validator.isValid(AgeCalculator.today().minusYears(120), null)).isTrue();
    }

    @Test
    void givenOver120YearsOld_whenValidated_thenItIsRejected() {
        assertThat(validator.isValid(AgeCalculator.today().minusYears(121), null)).isFalse();
    }
}