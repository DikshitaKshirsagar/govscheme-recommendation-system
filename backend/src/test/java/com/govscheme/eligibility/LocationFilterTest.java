package com.govscheme.eligibility;

import com.govscheme.eligibility.dto.RuleResult;
import com.govscheme.eligibility.dto.SchemeOutcome;
import com.govscheme.eligibility.service.LocationFilter;
import com.govscheme.profile.dto.ProfileResponse;
import com.govscheme.profile.entity.UserType;
import com.govscheme.scheme.entity.SchemeLocation;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LocationFilterTest {

    private static final long MAHARASHTRA = 1L;
    private static final long OTHER_STATE = 2L;
    private static final long PUNE = 10L;
    private static final long NASHIK = 11L;

    @Test
    void givenSchemeHasNoLocationRestriction_whenChecked_thenItIsAvailableEverywhere() {
        SchemeOutcome outcome = LocationFilter.check(List.of(), profile(OTHER_STATE, null));

        assertThat(outcome.result()).isEqualTo(RuleResult.MATCH);
    }

    @Test
    void givenWholeStateIsAllowed_whenUserLivesInThatState_thenSchemeMatches() {
        List<SchemeLocation> restrictions = List.of(location(MAHARASHTRA, null));

        SchemeOutcome outcome = LocationFilter.check(restrictions, profile(MAHARASHTRA, NASHIK));

        assertThat(outcome.result()).isEqualTo(RuleResult.MATCH);
    }

    @Test
    void givenSchemeIsForAnotherState_whenChecked_thenSchemeDoesNotMatch() {
        List<SchemeLocation> restrictions = List.of(location(MAHARASHTRA, null));

        SchemeOutcome outcome = LocationFilter.check(restrictions, profile(OTHER_STATE, null));

        assertThat(outcome.result()).isEqualTo(RuleResult.NO_MATCH);
    }

    @Test
    void givenSchemeIsForOneDistrict_whenUserLivesInThatDistrict_thenSchemeMatches() {
        List<SchemeLocation> restrictions = List.of(location(MAHARASHTRA, PUNE));

        SchemeOutcome outcome = LocationFilter.check(restrictions, profile(MAHARASHTRA, PUNE));

        assertThat(outcome.result()).isEqualTo(RuleResult.MATCH);
    }

    @Test
    void givenSchemeIsForOneDistrict_whenUserLivesInAnotherDistrict_thenSchemeDoesNotMatch() {
        List<SchemeLocation> restrictions = List.of(location(MAHARASHTRA, PUNE));

        SchemeOutcome outcome = LocationFilter.check(restrictions, profile(MAHARASHTRA, NASHIK));

        assertThat(outcome.result()).isEqualTo(RuleResult.NO_MATCH);
    }

    @Test
    void givenSchemeIsForOneDistrict_whenUserHasNoDistrict_thenMoreInfoIsNeeded() {
        List<SchemeLocation> restrictions = List.of(location(MAHARASHTRA, PUNE));

        SchemeOutcome outcome = LocationFilter.check(restrictions, profile(MAHARASHTRA, null));

        assertThat(outcome.result()).isEqualTo(RuleResult.MISSING_DATA);
        assertThat(outcome.missingFields()).containsExactly("districtId");
    }

    @Test
    void givenSchemeHasLocationRestriction_whenUserHasNoState_thenMoreInfoIsNeeded() {
        List<SchemeLocation> restrictions = List.of(location(MAHARASHTRA, null));

        SchemeOutcome outcome = LocationFilter.check(restrictions, profile(null, null));

        assertThat(outcome.result()).isEqualTo(RuleResult.MISSING_DATA);
        assertThat(outcome.missingFields()).containsExactly("stateId");
    }

    private static SchemeLocation location(Long stateId, Long districtId) {
        SchemeLocation location = new SchemeLocation();
        location.setStateId(stateId);
        location.setDistrictId(districtId);
        return location;
    }

    private static ProfileResponse profile(Long stateId, Long districtId) {
        return new ProfileResponse(
                UserType.OTHER, 30, "GENERAL",
                stateId, districtId, null, null,
                null, null, null, null);
    }
}