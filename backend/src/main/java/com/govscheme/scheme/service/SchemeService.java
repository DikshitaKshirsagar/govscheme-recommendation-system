package com.govscheme.scheme.service;

import com.govscheme.scheme.dto.SchemeResponse;
import com.govscheme.scheme.entity.Scheme;
import com.govscheme.scheme.entity.SchemeBenefit;
import com.govscheme.scheme.entity.SchemeDocument;
import com.govscheme.scheme.entity.SchemeLocation;
import com.govscheme.scheme.repository.SchemeRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.Comparator;

@Service
@Transactional(readOnly = true)
public class SchemeService {

    private final SchemeRepository schemes;

    public SchemeService(SchemeRepository schemes) {
        this.schemes = schemes;
    }

    public SchemeResponse getScheme(Long id, boolean isAdmin) {
        Scheme scheme = schemes.findWithDetailsById(id)
                .filter(s -> isAdmin || SchemeRepository.PUBLIC_STATUSES.contains(s.getStatus()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Scheme not found"));
        return toResponse(scheme);
    }

    private SchemeResponse toResponse(Scheme scheme) {
        return new SchemeResponse(
                scheme.getId(),
                scheme.getName(),
                scheme.getDescription(),
                scheme.getCategory(),
                scheme.getStatus(),
                scheme.getSource(),
                scheme.getLastVerifiedDate(),
                scheme.getOfficialLink(),
                scheme.getApplicationDeadline(),
                scheme.getBenefits().stream()
                        .sorted(Comparator.comparing(SchemeBenefit::getId))
                        .map(SchemeBenefit::getDescription)
                        .toList(),
                scheme.getDocuments().stream()
                        .sorted(Comparator.comparing(SchemeDocument::getId))
                        .map(SchemeDocument::getName)
                        .toList(),
                scheme.getLocations().stream()
                        .sorted(Comparator.comparing(SchemeLocation::getId))
                        .map(l -> new SchemeResponse.LocationRestriction(l.getStateId(), l.getDistrictId()))
                        .toList());
    }
}