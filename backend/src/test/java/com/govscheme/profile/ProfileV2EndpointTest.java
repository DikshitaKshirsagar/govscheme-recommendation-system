package com.govscheme.profile;

import com.govscheme.profile.service.AgeCalculator;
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
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
class ProfileV2EndpointTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository users;

    @Autowired
    private SchemeRepository schemes;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private EntityManager entityManager;

    private User user;

    @BeforeEach
    void createUserAndSchemes() {
        user = new User();
        user.setName("Profile V2 Tester");
        user.setEmail("v2@example.com");
        user.setPasswordHash("not-a-real-hash");
        user.setRole(User.Role.USER);
        user = users.saveAndFlush(user);

        addScheme("Women only", rule("gender", "=", "FEMALE"));
        addScheme("Disability 40 or more", rule("disabilityPercentage", ">=", "40"));
        addScheme("SC or ST", rule("category", "IN", "SC,ST"));
        addScheme("BPL ration card", rule("rationCardType", "IN", "BPL,ANTYODAYA"));
        entityManager.flush();
        entityManager.clear();
    }

    // ---------- the profile itself ----------

    @Test
    void ageIsComputedFromTheDateOfBirthAndASentAgeIsIgnored() throws Exception {
        LocalDate born = AgeCalculator.today().minusYears(30).minusDays(10);
        String body = """
                {"userType":"OTHER","age":99,"dateOfBirth":"%s","gender":"FEMALE"}
                """.formatted(born);

        postProfile(body).andExpect(status().isOk())
                .andExpect(jsonPath("$.age").value(30))
                .andExpect(jsonPath("$.dateOfBirth").value(born.toString()));

        mockMvc.perform(get("/api/v1/profile").header("Authorization", bearer()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.age").value(30))
                .andExpect(jsonPath("$.gender").value("FEMALE"));
    }

    @Test
    void valuesOutsideTheAllowedListsAreRejectedWithTheFieldName() throws Exception {
        String body = """
                {"userType":"OTHER","gender":"ROBOT","category":"Obc","maritalStatus":"x",
                 "education":{"educationLevel":"PHD"}}
                """;

        postProfile(body).andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.gender").exists())
                .andExpect(jsonPath("$.errors.category").exists())
                .andExpect(jsonPath("$.errors.maritalStatus").exists())
                .andExpect(jsonPath("$.errors['education.educationLevel']").exists());
    }

    @Test
    void aDateOfBirthInTheFutureIsRejected() throws Exception {
        String body = """
                {"userType":"OTHER","dateOfBirth":"%s"}
                """.formatted(AgeCalculator.today().plusDays(1));

        postProfile(body).andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.dateOfBirth").exists());
    }

    @Test
    void theUserTypeIsRequired() throws Exception {
        postProfile("{\"gender\":\"FEMALE\"}").andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.userType").exists());
    }

    // ---------- eligibility with the new fields ----------

    @Test
    void aWomenOnlySchemeIsShownToAWoman() throws Exception {
        postProfile(profileJson("\"gender\":\"FEMALE\",")).andExpect(status().isOk());

        mockMvc.perform(get("/api/v1/schemes/eligible").header("Authorization", bearer()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].name").value("Women only"))
                .andExpect(jsonPath("$[0].needsMoreInfo").value(false));
    }

    @Test
    void aWomenOnlySchemeIsHiddenFromAMan() throws Exception {
        postProfile(profileJson("\"gender\":\"MALE\",")).andExpect(status().isOk());

        mockMvc.perform(get("/api/v1/schemes/eligible").header("Authorization", bearer()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(0)));
    }

    @Test
    void aMissingGenderKeepsTheSchemeVisibleAsNeedsMoreInfo() throws Exception {
        postProfile(profileJson("")).andExpect(status().isOk());

        mockMvc.perform(get("/api/v1/schemes/eligible").header("Authorization", bearer()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].name").value("Women only"))
                .andExpect(jsonPath("$[0].needsMoreInfo").value(true))
                .andExpect(jsonPath("$[0].missingFields[0]").value("gender"));
    }

    @Test
    void everyKindOfNewRuleCanMatch() throws Exception {
        String body = """
                {"userType":"OTHER","gender":"FEMALE","category":"SC",
                 "disabilityPercentage":50,"rationCardType":"BPL"}
                """;
        postProfile(body).andExpect(status().isOk());

        mockMvc.perform(get("/api/v1/schemes/eligible").header("Authorization", bearer()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(4)))
                .andExpect(jsonPath("$[*].name", containsInAnyOrder(
                        "Women only", "Disability 40 or more", "SC or ST", "BPL ration card")));
    }

    // ---------- helpers ----------

    /** A profile of a 30-year-old with general category, no disability and an APL ration card. */
    private String profileJson(String genderPart) {
        LocalDate born = AgeCalculator.today().minusYears(30).minusDays(10);
        return """
                {"userType":"OTHER","dateOfBirth":"%s",%s"category":"GENERAL",
                 "disabilityPercentage":0,"rationCardType":"APL"}
                """.formatted(born, genderPart);
    }

    private org.springframework.test.web.servlet.ResultActions postProfile(String body) throws Exception {
        return mockMvc.perform(post("/api/v1/profile")
                .header("Authorization", bearer())
                .contentType(MediaType.APPLICATION_JSON)
                .content(body));
    }

    private void addScheme(String name, SchemeEligibilityRule rule) {
        Scheme scheme = new Scheme();
        scheme.setName(name);
        scheme.setDescription("Test description");
        scheme.setCategory("Other");
        scheme.setStatus(SchemeStatus.ACTIVE);
        scheme = schemes.saveAndFlush(scheme);
        rule.setScheme(scheme);
        entityManager.persist(rule);
    }

    private static SchemeEligibilityRule rule(String field, String operator, String value) {
        SchemeEligibilityRule rule = new SchemeEligibilityRule();
        rule.setField(field);
        rule.setOperator(operator);
        rule.setValue(value);
        rule.setLogicalGroup(1);
        return rule;
    }

    private String bearer() {
        return "Bearer " + jwtService.createToken(user.getId(), "USER").token();
    }
}