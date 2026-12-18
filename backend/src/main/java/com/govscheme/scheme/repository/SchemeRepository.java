package com.govscheme.scheme.repository;

import com.govscheme.scheme.entity.Scheme;
import com.govscheme.scheme.entity.SchemeStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface SchemeRepository extends JpaRepository<Scheme, Long> {

    /** The only statuses that normal users are allowed to see. */
    List<SchemeStatus> PUBLIC_STATUSES = List.of(SchemeStatus.ACTIVE, SchemeStatus.EXPIRING_SOON);

    List<Scheme> findByStatusIn(Collection<SchemeStatus> statuses);

    Optional<Scheme> findByIdAndStatusIn(Long id, Collection<SchemeStatus> statuses);

    default List<Scheme> findAllPublic() {
        return findByStatusIn(PUBLIC_STATUSES);
    }

    default Optional<Scheme> findPublicById(Long id) {
        return findByIdAndStatusIn(id, PUBLIC_STATUSES);
    }

    /** Loads a scheme with its benefits, documents and locations in a single query. */
    @Query("""
            select distinct s from Scheme s
              left join fetch s.benefits
              left join fetch s.documents
              left join fetch s.locations
             where s.id = :id
            """)
    Optional<Scheme> findWithDetailsById(@Param("id") Long id);

    /** Loads all public schemes together with their location rows, in a single query. */
    @Query("""
            select distinct s from Scheme s
              left join fetch s.locations
             where s.status in :statuses
             order by s.id
            """)
    List<Scheme> findByStatusInWithLocations(@Param("statuses") Collection<SchemeStatus> statuses);

    default List<Scheme> findAllPublicWithLocations() {
        return findByStatusInWithLocations(PUBLIC_STATUSES);
    }

    /** Marks ACTIVE schemes whose deadline is on or before the given date as EXPIRING_SOON. */
    @Modifying
    @Query("""
            update Scheme s
               set s.status = com.govscheme.scheme.entity.SchemeStatus.EXPIRING_SOON
             where s.status = com.govscheme.scheme.entity.SchemeStatus.ACTIVE
               and s.applicationDeadline is not null
               and s.applicationDeadline <= :cutoff
            """)
    int markExpiringSoon(@Param("cutoff") LocalDate cutoff);
}