package com.govscheme.recommendation.controller;

import com.govscheme.recommendation.dto.RecommendedSchemeResponse;
import com.govscheme.recommendation.service.UserRecommendationService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Comparator;
import java.util.List;

@RestController
@RequestMapping("/api/v1/recommendations")
public class RecommendationController {

    /** Highest relevance first. Schemes without a score go last, keeping their order. */
    private static final Comparator<RecommendedSchemeResponse> BY_RELEVANCE_DESCENDING =
            Comparator.comparing(RecommendedSchemeResponse::relevanceScore,
                    Comparator.nullsLast(Comparator.reverseOrder()));

    private final UserRecommendationService recommendations;

    public RecommendationController(UserRecommendationService recommendations) {
        this.recommendations = recommendations;
    }

    @GetMapping
    public List<RecommendedSchemeResponse> recommendations(@AuthenticationPrincipal Long userId) {
        return recommendations.recommendationsFor(userId).stream()
                .sorted(BY_RELEVANCE_DESCENDING) // stable sort: equal scores keep their order
                .toList();
    }
}