package com.govscheme.eligibility.service;

import com.govscheme.eligibility.dto.SchemeOutcome;
import com.govscheme.profile.dto.ProfileResponse;
import com.govscheme.scheme.entity.SchemeLocation;

import java.util.Collection;
import java.util.List;

/**
 * Funnel step 1: does the scheme apply to the user's state and district?
 * A scheme with no location rows is available everywhere.
 */
public final class LocationFilter {

    private LocationFilter() {
    }

    public static SchemeOutcome check(Collection<SchemeLocation> restrictions, ProfileResponse profile) {
        if (restrictions.isEmpty()) {
            return SchemeOutcome.match();
        }
        if (profile.stateId() == null) {
            return SchemeOutcome.missingData(List.of("stateId"));
        }

        List<SchemeLocation> inUsersState = restrictions.stream()
                .filter(r -> r.getStateId().equals(profile.stateId()))
                .toList();
        if (inUsersState.isEmpty()) {
            return SchemeOutcome.noMatch();
        }

        boolean wholeStateAllowed = inUsersState.stream().anyMatch(r -> r.getDistrictId() == null);
        if (wholeStateAllowed) {
            return SchemeOutcome.match();
        }

        if (profile.districtId() == null) {
            return SchemeOutcome.missingData(List.of("districtId"));
        }
        boolean districtAllowed = inUsersState.stream()
                .anyMatch(r -> r.getDistrictId().equals(profile.districtId()));
        return districtAllowed ? SchemeOutcome.match() : SchemeOutcome.noMatch();
    }
}