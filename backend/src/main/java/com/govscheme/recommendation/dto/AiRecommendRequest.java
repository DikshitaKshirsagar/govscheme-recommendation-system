package com.govscheme.recommendation.dto;

import com.govscheme.profile.dto.ProfileResponse;

import java.util.List;

/**
 * What the backend sends to the AI service (POST /ai/recommend):
 * the user's profile and the schemes the user is already eligible for.
 */
public record AiRecommendRequest(ProfileResponse profile, List<Scheme> schemes) {

    /** The small part of a scheme that the AI service needs for ranking. */
    public record Scheme(Long id, String name, String description, String category) {
    }
}