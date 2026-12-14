package com.govscheme.profile.repository;

import com.govscheme.profile.entity.OccupationDetails;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OccupationDetailsRepository extends JpaRepository<OccupationDetails, Long> {

    Optional<OccupationDetails> findByProfileId(Long profileId);
}