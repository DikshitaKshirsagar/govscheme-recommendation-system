package com.govscheme.profile.repository;

import com.govscheme.profile.entity.IncomeDetails;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IncomeDetailsRepository extends JpaRepository<IncomeDetails, Long> {

    Optional<IncomeDetails> findByProfileId(Long profileId);
}