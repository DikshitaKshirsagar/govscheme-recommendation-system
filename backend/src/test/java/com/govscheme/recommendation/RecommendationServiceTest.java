package com.govscheme.recommendation;

import com.govscheme.eligibility.dto.EligibleSchemeResponse;
import com.govscheme.profile.dto.ProfileResponse;
import com.govscheme.profile.entity.UserType;
import com.govscheme.recommendation.dto.AiRecommendRequest;
import com.govscheme.recommendation.dto.AiRecommendResponse;
import com.govscheme.recommendation.dto.RecommendedSchemeResponse;
import com.govscheme.recommendation.service.AiRecommendationClient;
import com.govscheme.recommendation.service.AiServiceException;
import com.govscheme.recommendation.service.RecommendationService;
import com.govscheme.scheme.entity.SchemeStatus;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

import static org.assertj.core.api.Assertions.assertThat;

class RecommendationServiceTest {

    private final ProfileResponse profile = new ProfileResponse(
            UserType.STUDENT, 20, "GENERAL",
            null, null, null, null,
            null, null, null, null);

    @Test
    void givenAiReturnsScores_whenRanked_thenScoreAndExplanationAreMergedOntoEachScheme() {
        RecommendationService service = serviceWith(request -> new AiRecommendResponse(List.of(
                new AiRecommendResponse.Result(2L, 0.9, List.of("Strong match")),
                new AiRecommendResponse.Result(1L, 0.4, List.of("Weak match")))));

        List<RecommendedSchemeResponse> ranked = service.rank(
                List.of(eligible(1L, "First"), eligible(2L, "Second")), profile);

        assertThat(ranked).hasSize(2);
        RecommendedSchemeResponse first = byId(ranked, 1L);
        RecommendedSchemeResponse second = byId(ranked, 2L);
        assertThat(first.relevanceScore()).isEqualTo(0.4);
        assertThat(first.explanation()).containsExactly("Weak match");
        assertThat(second.relevanceScore()).isEqualTo(0.9);
        assertThat(second.explanation()).containsExactly("Strong match");
    }

    @Test
    void givenEligibleDetailsExist_whenRanked_thenTheyAreKept() {
        RecommendationService service = serviceWith(request -> new AiRecommendResponse(List.of(
                new AiRecommendResponse.Result(1L, 0.7, List.of()))));
        EligibleSchemeResponse scheme = new EligibleSchemeResponse(
                1L, "Needs income", "Description", "Education", SchemeStatus.ACTIVE, null,
                true, List.of("annualIncome"), List.of());

        RecommendedSchemeResponse result = service.rank(List.of(scheme), profile).get(0);

        assertThat(result.name()).isEqualTo("Needs income");
        assertThat(result.needsMoreInfo()).isTrue();
        assertThat(result.missingFields()).containsExactly("annualIncome");
    }

    @Test
    void givenAiSkipsAScheme_whenRanked_thenSchemeIsKeptWithoutAScore() {
        RecommendationService service = serviceWith(request -> new AiRecommendResponse(List.of(
                new AiRecommendResponse.Result(1L, 0.8, List.of("Match")))));

        List<RecommendedSchemeResponse> ranked = service.rank(
                List.of(eligible(1L, "Scored"), eligible(2L, "Skipped")), profile);

        assertThat(ranked).hasSize(2);
        RecommendedSchemeResponse skipped = byId(ranked, 2L);
        assertThat(skipped.relevanceScore()).isNull();
        assertThat(skipped.explanation()).isEmpty();
    }

    @Test
    void givenAiReturnsNothingUsable_whenRanked_thenSchemesAreKeptWithoutScores() {
        RecommendationService service = serviceWith(request -> null);

        List<RecommendedSchemeResponse> ranked = service.rank(List.of(eligible(1L, "Only")), profile);

        assertThat(ranked).hasSize(1);
        assertThat(ranked.get(0).relevanceScore()).isNull();
    }

    @Test
    void givenNoEligibleSchemes_whenRanked_thenAiIsNotCalled() {
        AtomicBoolean called = new AtomicBoolean(false);
        RecommendationService service = serviceWith(request -> {
            called.set(true);
            return new AiRecommendResponse(List.of());
        });

        List<RecommendedSchemeResponse> ranked = service.rank(List.of(), profile);

        assertThat(ranked).isEmpty();
        assertThat(called).isFalse();
    }

    @Test
    void whenRanked_thenOnlyTheProfileAndTheSchemeBasicsAreSentToTheAiService() {
        AtomicReference<AiRecommendRequest> sent = new AtomicReference<>();
        RecommendationService service = serviceWith(request -> {
            sent.set(request);
            return new AiRecommendResponse(List.of());
        });

        service.rank(List.of(eligible(7L, "Scheme seven")), profile);

        assertThat(sent.get().profile()).isEqualTo(profile);
        assertThat(sent.get().schemes()).containsExactly(
                new AiRecommendRequest.Scheme(7L, "Scheme seven", "Description", "Education"));
    }

    // ---------- retry and fallback (Day 40) ----------

    @Test
    void givenFirstCallFailsButRetrySucceeds_whenRanked_thenSchemesAreRanked() {
        AtomicInteger calls = new AtomicInteger();
        RecommendationService service = serviceWith(request -> {
            if (calls.incrementAndGet() == 1) {
                throw new AiServiceException("first call failed");
            }
            return new AiRecommendResponse(List.of(new AiRecommendResponse.Result(1L, 0.6, List.of("Match"))));
        });

        List<RecommendedSchemeResponse> ranked = service.rank(List.of(eligible(1L, "Only")), profile);

        assertThat(calls).hasValue(2);
        assertThat(ranked.get(0).relevanceScore()).isEqualTo(0.6);
    }

    @Test
    void givenAiFailsTwice_whenRanked_thenEligibleSchemesAreReturnedUnranked() {
        AtomicInteger calls = new AtomicInteger();
        RecommendationService service = serviceWith(request -> {
            calls.incrementAndGet();
            throw new AiServiceException("AI service is down");
        });

        List<RecommendedSchemeResponse> ranked = service.rank(
                List.of(eligible(1L, "First"), eligible(2L, "Second")), profile);

        assertThat(calls).hasValue(2); // one call plus exactly one retry
        assertThat(ranked).extracting(RecommendedSchemeResponse::id).containsExactly(1L, 2L);
        assertThat(ranked).allSatisfy(scheme -> {
            assertThat(scheme.relevanceScore()).isNull();
            assertThat(scheme.explanation()).isEmpty();
        });
    }

    @Test
    void givenAiThrowsAnUnexpectedError_whenRanked_thenEligibleSchemesAreStillReturned() {
        RecommendationService service = serviceWith(request -> {
            throw new IllegalStateException("something unexpected");
        });

        List<RecommendedSchemeResponse> ranked = service.rank(List.of(eligible(1L, "Only")), profile);

        assertThat(ranked).hasSize(1);
        assertThat(ranked.get(0).relevanceScore()).isNull();
    }

    // ---------- helpers ----------

    private static RecommendationService serviceWith(AiRecommendationClient client) {
        return new RecommendationService(client, 0); // no wait before the retry, to keep tests fast
    }

    private static RecommendedSchemeResponse byId(List<RecommendedSchemeResponse> schemes, Long id) {
        return schemes.stream().filter(s -> s.id().equals(id)).findFirst().orElseThrow();
    }

    private static EligibleSchemeResponse eligible(Long id, String name) {
        return new EligibleSchemeResponse(
                id, name, "Description", "Education", SchemeStatus.ACTIVE, null,
                false, List.of(), List.of());
    }
}