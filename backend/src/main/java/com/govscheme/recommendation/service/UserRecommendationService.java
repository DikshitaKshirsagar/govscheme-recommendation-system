package com.govscheme.recommendation.service;

import com.govscheme.eligibility.dto.EligibleSchemeResponse;
import com.govscheme.eligibility.service.EligibilityService;
import com.govscheme.profile.dto.ProfileResponse;
import com.govscheme.profile.service.ProfileService;
import com.govscheme.recommendation.dto.RecommendedSchemeResponse;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Builds the recommendations for one user:
 * load the profile, find the eligible schemes, then rank them.
 *
 * Not transactional on purpose: each step uses its own short database transaction,
 * so no transaction stays open while waiting for the AI service.
 */
@Service
public class UserRecommendationService {

    private final ProfileService profiles;
    private final EligibilityService eligibility;
    private final RecommendationService ranking;

    public UserRecommendationService(ProfileService profiles,
                                     EligibilityService eligibility,
                                     RecommendationService ranking) {
        this.profiles = profiles;
        this.eligibility = eligibility;
        this.ranking = ranking;
    }

    public List<RecommendedSchemeResponse> recommendationsFor(Long userId) {
        ProfileResponse profile = profiles.get(userId);
        List<EligibleSchemeResponse> eligible = eligibility.findEligibleSchemes(profile);
        return ranking.rank(eligible, profile);
    }
}