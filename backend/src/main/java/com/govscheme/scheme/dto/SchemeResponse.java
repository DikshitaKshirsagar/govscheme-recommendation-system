package com.govscheme.scheme.dto;

import com.govscheme.scheme.entity.SchemeStatus;

import java.time.LocalDate;
import java.util.List;

public record SchemeResponse(
        Long id,
        String name,
        String description,
        String category,
        SchemeStatus status,
        String source,
        LocalDate lastVerifiedDate,
        String officialLink,
        LocalDate applicationDeadline,
        List<String> benefits,
        List<String> documents,
        List<LocationRestriction> locations) {

    public record LocationRestriction(Long stateId, Long districtId) {
    }
}