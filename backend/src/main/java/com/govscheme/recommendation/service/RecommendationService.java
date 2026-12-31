package com.govscheme.recommendation.service;

import com.govscheme.eligibility.dto.EligibleScheme;
import com.govscheme.profile.dto.ProfileResponse;
import com.govscheme.recommendation.dto.AiRecommendRequest;
import com.govscheme.recommendation.dto.AiRecommendResponse;
import com.govscheme.recommendation.dto.RecommendedSchemeResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Ranks the schemes a user is eligible for, using the AI service.
 * If the AI service fails, it is tried once more; if that also fails,
 * the eligible schemes are returned unranked instead of failing the request.
 *
 * Nothing about the user is ever written to the log, only error messages.
 */
@Service
public class RecommendationService {

    private static final Logger log = LoggerFactory.getLogger(RecommendationService.class);

    private static final int MAX_ATTEMPTS = 2; // the first call plus one retry

    private final AiRecommendationClient aiClient;
    private final long retryBackoffMs;

    public RecommendationService(AiRecommendationClient aiClient,
                                 @Value("${ai.service.retry-backoff-ms}") long retryBackoffMs) {
        this.aiClient = aiClient;
        this.retryBackoffMs = retryBackoffMs;
    }

    public List<RecommendedSchemeResponse> rank(List<EligibleScheme> eligible, ProfileResponse profile) {
        if (eligible.isEmpty()) {
            return List.of();
        }

        AiRecommendResponse response = callAiWithOneRetry(toRequest(eligible, profile));
        if (response == null) {
            return unranked(eligible);
        }

        Map<Long, AiRecommendResponse.Result> resultsById = indexById(response);
        return eligible.stream()
                .map(scheme -> merge(scheme, resultsById.get(scheme.summary().id())))
                .toList();
    }

    /** Returns the AI answer, or null if both attempts failed. */
    private AiRecommendResponse callAiWithOneRetry(AiRecommendRequest request) {
        for (int attempt = 1; attempt <= MAX_ATTEMPTS; attempt++) {
            try {
                return aiClient.recommend(request);
            } catch (RuntimeException ex) {
                log.warn("AI service call failed (attempt {} of {}): {}", attempt, MAX_ATTEMPTS, ex.getMessage());
                if (attempt < MAX_ATTEMPTS && !waitBeforeRetry()) {
                    break;
                }
            }
        }
        log.warn("AI service unavailable, returning eligible schemes without ranking");
        return null;
    }

    /** Waits a short time before the retry. Returns false if the thread was interrupted. */
    private boolean waitBeforeRetry() {
        if (retryBackoffMs <= 0) {
            return true;
        }
        try {
            Thread.sleep(retryBackoffMs);
            return true;
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
            return false;
        }
    }

    private static List<RecommendedSchemeResponse> unranked(List<EligibleScheme> eligible) {
        return eligible.stream()
                .map(scheme -> RecommendedSchemeResponse.of(scheme.summary(), null, List.of()))
                .toList();
    }

    private static AiRecommendRequest toRequest(List<EligibleScheme> eligible, ProfileResponse profile) {
        List<AiRecommendRequest.Scheme> schemes = eligible.stream()
                .map(scheme -> new AiRecommendRequest.Scheme(
                        scheme.summary().id(),
                        scheme.summary().name(),
                        scheme.summary().description(),
                        scheme.summary().category(),
                        scheme.rules().stream()
                                .map(rule -> new AiRecommendRequest.Rule(
                                        rule.field(), rule.operator(), rule.value(), rule.logicalGroup()))
                                .toList(),
                        scheme.stateIds(),
                        scheme.districtIds()))
                .toList();
        return new AiRecommendRequest(AiRecommendRequest.Profile.from(profile), schemes);
    }

    private static Map<Long, AiRecommendResponse.Result> indexById(AiRecommendResponse response) {
        Map<Long, AiRecommendResponse.Result> byId = new HashMap<>();
        if (response.results() == null) {
            return byId;
        }
        for (AiRecommendResponse.Result result : response.results()) {
            if (result != null && result.id() != null) {
                byId.putIfAbsent(result.id(), result);
            }
        }
        return byId;
    }

    private static RecommendedSchemeResponse merge(EligibleScheme scheme, AiRecommendResponse.Result result) {
        if (result == null) {
            return RecommendedSchemeResponse.of(scheme.summary(), null, List.of());
        }
        return RecommendedSchemeResponse.of(scheme.summary(), result.relevanceScore(), result.explanation());
    }
}