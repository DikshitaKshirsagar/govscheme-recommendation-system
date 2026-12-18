package com.govscheme.eligibility;

import com.govscheme.profile.dto.ProfileRequest;
import com.govscheme.profile.entity.UserType;
import com.govscheme.profile.service.ProfileService;
import com.govscheme.scheme.entity.Scheme;
import com.govscheme.scheme.entity.SchemeEligibilityRule;
import com.govscheme.scheme.entity.SchemeStatus;
import com.govscheme.scheme.repository.SchemeRepository;
import com.govscheme.security.JwtService;
import com.govscheme.user.entity.User;
import com.govscheme.user.repository.UserRepository;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
class EligibleEndpointTest {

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

    @Autowired
    private EntityManager entityManager;

    private User user;

    @BeforeEach
    void createStudentWithoutIncome() {
        user = new User();
        user.setName("Test Student");
        user.setEmail("student@example.com");
        user.setPasswordHash("not-a-real-hash");
        user.setRole(User.Role.USER);
        user = users.saveAndFlush(user);

        // A 20-year-old student who has NOT entered an income
        profiles.save(user.getId(), new ProfileRequest(
                UserType.STUDENT, 20, "GENERAL",
                null, null, null, null,
                null, null, null, null));
    }

    @Test
    void returnsMatchingAndNeedsMoreInfoSchemesAndHidesTheRest() throws Exception {
        addScheme("Matching scheme", SchemeStatus.ACTIVE,
                rule("userType", "=", "STUDENT", 1));

        addScheme("Needs income", SchemeStatus.ACTIVE,
                rule("userType", "=", "STUDENT", 1),
                rule("annualIncome", "<=", "250000", 1));

        addScheme("Failing age", SchemeStatus.ACTIVE,
                rule("age", ">=", "60", 1));

        addScheme("Failing user type", SchemeStatus.ACTIVE,
                rule("userType", "=", "FARMER", 1));

        addScheme("Failure beats missing data", SchemeStatus.ACTIVE,
                rule("annualIncome", "<=", "250000", 1),
                rule("userType", "=", "FARMER", 1));

        addScheme("Draft scheme", SchemeStatus.DRAFT,
                rule("userType", "=", "STUDENT", 1));

        flushAndClear();

        mockMvc.perform(get("/api/v1/schemes/eligible").header("Authorization", bearer()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[*].name", containsInAnyOrder("Matching scheme", "Needs income")))
                .andExpect(jsonPath("$[?(@.name=='Matching scheme')].needsMoreInfo").value(false))
                .andExpect(jsonPath("$[?(@.name=='Needs income')].needsMoreInfo").value(true))
                .andExpect(jsonPath("$[?(@.name=='Needs income')].missingFields[0]").value("annualIncome"));
    }

    @Test
    void returnsAnEmptyListWhenNothingMatches() throws Exception {
        addScheme("Failing age", SchemeStatus.ACTIVE,
                rule("age", ">=", "60", 1));

        flushAndClear();

        mockMvc.perform(get("/api/v1/schemes/eligible").header("Authorization", bearer()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(0)));
    }

    private void addScheme(String name, SchemeStatus status, SchemeEligibilityRule... rules) {
        Scheme scheme = new Scheme();
        scheme.setName(name);
        scheme.setDescription("Test description");
        scheme.setCategory("Education");
        scheme.setStatus(status);
        scheme = schemes.saveAndFlush(scheme);

        for (SchemeEligibilityRule rule : rules) {
            rule.setScheme(scheme);
            entityManager.persist(rule);
        }
    }

    private static SchemeEligibilityRule rule(String field, String operator, String value, int group) {
        SchemeEligibilityRule rule = new SchemeEligibilityRule();
        rule.setField(field);
        rule.setOperator(operator);
        rule.setValue(value);
        rule.setLogicalGroup(group);
        return rule;
    }

    private void flushAndClear() {
        entityManager.flush();
        entityManager.clear();
    }

    private String bearer() {
        return "Bearer " + jwtService.createToken(user.getId(), "USER").token();
    }
}