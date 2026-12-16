package com.govscheme.scheme.controller;

import com.govscheme.scheme.dto.SchemeResponse;
import com.govscheme.scheme.service.SchemeService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/schemes")
public class SchemeController {

    private static final String ADMIN_AUTHORITY = "ROLE_ADMIN";

    private final SchemeService schemeService;

    public SchemeController(SchemeService schemeService) {
        this.schemeService = schemeService;
    }

    @GetMapping("/{id}")
    public SchemeResponse getScheme(@PathVariable Long id, Authentication authentication) {
        boolean isAdmin = authentication.getAuthorities().stream()
                .anyMatch(a -> ADMIN_AUTHORITY.equals(a.getAuthority()));
        return schemeService.getScheme(id, isAdmin);
    }
}