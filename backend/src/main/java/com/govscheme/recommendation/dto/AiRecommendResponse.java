package com.govscheme.recommendation.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

/** What the AI service sends back, already sorted with the best match first. */
@JsonIgnoreProperties(ignoreUnknown = true)
public record AiRecommendResponse(List<Result> results) {

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Result(Long id, Double relevanceScore, List<String> explanation) {
    }
}