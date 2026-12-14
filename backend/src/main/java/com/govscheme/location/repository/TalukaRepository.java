package com.govscheme.location.repository;

import com.govscheme.location.entity.Taluka;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TalukaRepository extends JpaRepository<Taluka, Long> {

    List<Taluka> findByDistrictIdOrderByNameAsc(Long districtId);
}