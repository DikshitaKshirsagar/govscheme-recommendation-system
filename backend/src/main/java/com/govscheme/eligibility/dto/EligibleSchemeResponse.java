package com.govscheme.eligibility.dto;

import com.govscheme.scheme.entity.SchemeStatus;

import java.time.LocalDate;
import java.util.List;

/**
 * One scheme in the "eligible schemes" list.
 *
 * @param needsMoreInfo true if the user's profile lacks data needed to decide eligibility
 * @param missingFields profile fields to fill in (empty unless needsMoreInfo is true)
 * @param matchReasons  plain-language reasons why the user qualifies (empty if needsMoreInfo is true)
 */
public record EligibleSchemeResponse(
        Long id,
        String name,
        String description,
        String category,
        SchemeStatus status,
        LocalDate applicationDeadline,
        boolean needsMoreInfo,
        List<String> missingFields,
        List<String> matchReasons) {
}