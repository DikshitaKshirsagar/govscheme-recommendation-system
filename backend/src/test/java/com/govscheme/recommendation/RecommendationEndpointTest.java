package com.govscheme.recommendation;

import com.govscheme.profile.dto.ProfileRequest;
import com.govscheme.profile.entity.UserType;
import com.govscheme.profile.service.ProfileService;
import com.govscheme.recommendation.dto.AiRecommendResponse;
import com.govscheme.recommendation.service.AiRecommendationClient;
import com.govscheme.recommendation.service.AiServiceException;
import com.govscheme.scheme.entity.Scheme;
import com.govscheme.scheme.entity.SchemeStatus;
import com.govscheme.scheme.repository.SchemeRepository;
import com.govscheme.security.JwtService;
import com.govscheme.user.entity.User;
import com.govscheme.user.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.nullValue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
class RecommendationEndpointTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository users;

    @Autowired
    private SchemeRepository schemes;

    @Autowired
    private ProfileService profiles;

    @Autowired
    private JwtService jwtService;

    // The real HTTP client is replaced by a fake, so no AI service is needed
    @MockitoBean
    private AiRecommendationClient aiClient;

    private User user;
    private Scheme first;
    private Scheme second;

    @BeforeEach
    void createUserAndTwoSchemes() {
        user = new User();
        user.setName("Test Student");
        user.setEmail("recommend@example.com");
        user.setPasswordHash("not-a-real-hash");
        user.setRole(User.Role.USER);
        user = users.saveAndFlush(user);

        // Schemes without rules have no conditions, so both are eligible
        first = saveScheme("First scheme");
        second = saveScheme("Second scheme");
    }

    @Test
    void sortsByRelevanceEvenWhenTheAiReturnsThemOutOfOrder() throws Exception {
        saveProfile();
        when(aiClient.recommend(any())).thenReturn(new AiRecommendResponse(List.of(
                new AiRecommendResponse.Result(first.getId(), 0.3, List.of("Weaker match")),
                new AiRecommendResponse.Result(second.getId(), 0.9, List.of("Stronger match")))));

        mockMvc.perform(get("/api/v1/recommendations").header("Authorization", bearer()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].name").value("Second scheme"))
                .andExpect(jsonPath("$[0].relevanceScore").value(0.9))
                .andExpect(jsonPath("$[0].explanation[0]").value("Stronger match"))
                .andExpect(jsonPath("$[1].name").value("First scheme"))
                .andExpect(jsonPath("$[1].relevanceScore").value(0.3));
    }

    @Test
    void returnsTheEligibleSchemesUnrankedWhenTheAiServiceFails() throws Exception {
        saveProfile();
        when(aiClient.recommend(any())).thenThrow(new AiServiceException("AI service is down"));

        mockMvc.perform(get("/api/v1/recommendations").header("Authorization", bearer()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].relevanceScore").value(nullValue()))
                .andExpect(jsonPath("$[1].relevanceScore").value(nullValue()))
                .andExpect(jsonPath("$[0].explanation", hasSize(0)));
    }

    @Test
    void returns404WhenTheUserHasNoProfile() throws Exception {
        mockMvc.perform(get("/api/v1/recommendations").header("Authorization", bearer()))
                .andExpect(status().isNotFound());
    }

    @Test
    void returns401WithoutAToken() throws Exception {
        mockMvc.perform(get("/api/v1/recommendations"))
                .andExpect(status().isUnauthorized());
    }

    private void saveProfile() {
        profiles.save(user.getId(), new ProfileRequest(
                UserType.STUDENT, 20, "GENERAL",
                null, null, null, null,
                null, null, null, null));
    }

    private Scheme saveScheme(String name) {
        Scheme scheme = new Scheme();
        scheme.setName(name);
        scheme.setDescription("Test description");
        scheme.setCategory("Education");
        scheme.setStatus(SchemeStatus.ACTIVE);
        return schemes.saveAndFlush(scheme);
    }

    private String bearer() {
        return "Bearer " + jwtService.createToken(user.getId(), "USER").token();
    }
}