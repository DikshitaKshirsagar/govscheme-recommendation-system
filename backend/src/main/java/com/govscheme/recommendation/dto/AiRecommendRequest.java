package com.govscheme.recommendation.dto;

import com.govscheme.profile.dto.ProfileRequest;
import com.govscheme.profile.dto.ProfileResponse;
import com.govscheme.profile.entity.UserType;

import java.util.List;

/**
 * What the backend sends to the AI service (POST /ai/recommend):
 * a reduced profile and the schemes the user is already eligible for.
 */
public record AiRecommendRequest(Profile profile, List<Scheme> schemes) {

    /**
     * Only the profile fields that the AI service uses for ranking.
     * Sensitive fields (gender, category, disability, ration card, minority, marital status,
     * date of birth) are deliberately left out. Eligibility rules in the backend handle those.
     */
    public record Profile(UserType userType,
                          Integer age,
                          Long stateId,
                          Long districtId,
                          Long talukaId,
                          Long localityId,
                          ProfileRequest.Education education,
                          ProfileRequest.Occupation occupation,
                          ProfileRequest.Income income,
                          ProfileRequest.Family family) {

        public static Profile from(ProfileResponse profile) {
            return new Profile(
                    profile.userType(),
                    profile.age(),
                    profile.stateId(),
                    profile.districtId(),
                    profile.talukaId(),
                    profile.localityId(),
                    profile.education(),
                    profile.occupation(),
                    profile.income(),
                    profile.family());
        }
    }

    /**
     * A scheme as the AI service sees it.
     *
     * @param rules       the scheme's eligibility rules (empty if it has none)
     * @param stateIds    states the scheme is limited to (empty means available everywhere)
     * @param districtIds districts the scheme is limited to (empty means the whole state)
     */
    public record Scheme(Long id, String name, String description, String category,
                         List<Rule> rules, List<Long> stateIds, List<Long> districtIds) {

        /** A scheme without rules or locations. */
        public Scheme(Long id, String name, String description, String category) {
            this(id, name, description, category, List.of(), List.of(), List.of());
        }
    }

    /** One eligibility rule. Rules with the same logicalGroup are AND, different groups are OR. */
    public record Rule(String field, String operator, String value, int logicalGroup) {
    }
}