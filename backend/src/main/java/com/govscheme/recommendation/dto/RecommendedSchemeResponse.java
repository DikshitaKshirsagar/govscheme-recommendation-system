package com.govscheme.recommendation.dto;

import com.govscheme.eligibility.dto.EligibleSchemeResponse;
import com.govscheme.scheme.entity.SchemeStatus;

import java.time.LocalDate;
import java.util.List;

/**
 * One scheme in the recommendations list: an eligible scheme plus its relevance ranking.
 *
 * @param relevanceScore how relevant the scheme is for this user, from 0 to 1.
 *                       It only says how well the scheme fits the user's profile;
 *                       it does not predict whether the user will be approved.
 *                       Null if the AI service was not available.
 * @param explanation    short reasons from the AI service (empty if the AI service was not available)
 */
public record RecommendedSchemeResponse(
        Long id,
        String name,
        String description,
        String category,
        SchemeStatus status,
        LocalDate applicationDeadline,
        boolean needsMoreInfo,
        List<String> missingFields,
        List<String> matchReasons,
        Double relevanceScore,
        List<String> explanation) {

    public static RecommendedSchemeResponse of(EligibleSchemeResponse scheme,
                                               Double relevanceScore,
                                               List<String> explanation) {
        return new RecommendedSchemeResponse(
                scheme.id(),
                scheme.name(),
                scheme.description(),
                scheme.category(),
                scheme.status(),
                scheme.applicationDeadline(),
                scheme.needsMoreInfo(),
                scheme.missingFields(),
                scheme.matchReasons(),
                relevanceScore,
                explanation == null ? List.of() : List.copyOf(explanation));
    }
}