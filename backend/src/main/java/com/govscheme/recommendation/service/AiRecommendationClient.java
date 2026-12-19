package com.govscheme.recommendation.service;

import com.govscheme.recommendation.dto.AiRecommendRequest;
import com.govscheme.recommendation.dto.AiRecommendResponse;

/** The outbound call to the AI service. Kept as an interface so it can be replaced in tests. */
public interface AiRecommendationClient {

    /**
     * Asks the AI service to rank the given schemes for the given profile.
     *
     * @throws AiServiceException if the AI service cannot be reached or answers with an error
     */
    AiRecommendResponse recommend(AiRecommendRequest request);
}