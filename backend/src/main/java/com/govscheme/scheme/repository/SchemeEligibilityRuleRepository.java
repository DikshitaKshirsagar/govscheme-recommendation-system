package com.govscheme.scheme.repository;

import com.govscheme.scheme.entity.SchemeEligibilityRule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Collection;
import java.util.List;

public interface SchemeEligibilityRuleRepository extends JpaRepository<SchemeEligibilityRule, Long> {

    /** Loads the rules of many schemes in one query. */
    @Query("""
            select r from SchemeEligibilityRule r
              join fetch r.scheme s
             where s.id in :schemeIds
             order by s.id, r.logicalGroup, r.id
            """)
    List<SchemeEligibilityRule> findAllBySchemeIds(@Param("schemeIds") Collection<Long> schemeIds);
}