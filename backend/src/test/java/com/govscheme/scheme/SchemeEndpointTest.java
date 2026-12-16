package com.govscheme.scheme;

import com.govscheme.scheme.entity.Scheme;
import com.govscheme.scheme.entity.SchemeBenefit;
import com.govscheme.scheme.entity.SchemeStatus;
import com.govscheme.scheme.repository.SchemeRepository;
import com.govscheme.security.JwtService;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
class SchemeEndpointTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private SchemeRepository schemes;

    @Autowired
    private EntityManager entityManager;

    @Autowired
    private JwtService jwtService;

    @Test
    void draftSchemeReturns404ForNormalUser() throws Exception {
        Scheme draft = saveScheme("Draft scheme", SchemeStatus.DRAFT);

        mockMvc.perform(get("/api/v1/schemes/" + draft.getId())
                        .header("Authorization", bearer("USER")))
                .andExpect(status().isNotFound());
    }

    @Test
    void draftSchemeReturns200ForAdmin() throws Exception {
        Scheme draft = saveScheme("Draft scheme", SchemeStatus.DRAFT);

        mockMvc.perform(get("/api/v1/schemes/" + draft.getId())
                        .header("Authorization", bearer("ADMIN")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("DRAFT"));
    }

    @Test
    void activeSchemeShowsDetailsSourceAndVerifiedDate() throws Exception {
        Scheme active = saveScheme("Active scheme", SchemeStatus.ACTIVE);

        mockMvc.perform(get("/api/v1/schemes/" + active.getId())
                        .header("Authorization", bearer("USER")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Active scheme"))
                .andExpect(jsonPath("$.source").value("Test source"))
                .andExpect(jsonPath("$.lastVerifiedDate").value("2026-12-01"))
                .andExpect(jsonPath("$.benefits[0]").value("Test benefit"));
    }

    @Test
    void missingSchemeReturns404() throws Exception {
        mockMvc.perform(get("/api/v1/schemes/999999")
                        .header("Authorization", bearer("USER")))
                .andExpect(status().isNotFound());
    }

    @Test
    void requestWithoutTokenReturns401() throws Exception {
        mockMvc.perform(get("/api/v1/schemes/1"))
                .andExpect(status().isUnauthorized());
    }

    private String bearer(String role) {
        return "Bearer " + jwtService.createToken(1L, role).token();
    }

    private Scheme saveScheme(String name, SchemeStatus status) {
        Scheme scheme = new Scheme();
        scheme.setName(name);
        scheme.setDescription("Test description");
        scheme.setCategory("Education");
        scheme.setStatus(status);
        scheme.setSource("Test source");
        scheme.setLastVerifiedDate(LocalDate.of(2026, 12, 1));
        scheme = schemes.saveAndFlush(scheme);

        SchemeBenefit benefit = new SchemeBenefit();
        benefit.setScheme(scheme);
        benefit.setDescription("Test benefit");
        entityManager.persist(benefit);

        entityManager.flush();
        entityManager.clear();
        return scheme;
    }
}