package com.govscheme.location.repository;

import com.govscheme.location.entity.Locality;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LocalityRepository extends JpaRepository<Locality, Long> {

    List<Locality> findByTalukaIdOrderByNameAsc(Long talukaId);
}