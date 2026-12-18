package com.govscheme.scheme.controller;

import com.govscheme.eligibility.dto.EligibleSchemeResponse;
import com.govscheme.eligibility.service.EligibilityService;
import com.govscheme.scheme.dto.SchemeResponse;
import com.govscheme.scheme.service.SchemeService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/schemes")
public class SchemeController {

    private static final String ADMIN_AUTHORITY = "ROLE_ADMIN";

    private final SchemeService schemeService;
    private final EligibilityService eligibilityService;

    public SchemeController(SchemeService schemeService, EligibilityService eligibilityService) {
        this.schemeService = schemeService;
        this.eligibilityService = eligibilityService;
    }

    @GetMapping("/eligible")
    public List<EligibleSchemeResponse> eligible(@AuthenticationPrincipal Long userId) {
        return eligibilityService.findEligibleSchemes(userId);
    }

    @GetMapping("/{id}")
    public SchemeResponse getScheme(@PathVariable Long id, Authentication authentication) {
        boolean isAdmin = authentication.getAuthorities().stream()
                .anyMatch(a -> ADMIN_AUTHORITY.equals(a.getAuthority()));
        return schemeService.getScheme(id, isAdmin);
    }
}