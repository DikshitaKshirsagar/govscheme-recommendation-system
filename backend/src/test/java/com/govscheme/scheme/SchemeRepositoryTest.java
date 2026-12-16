package com.govscheme.scheme;

import com.govscheme.scheme.entity.Scheme;
import com.govscheme.scheme.entity.SchemeStatus;
import com.govscheme.scheme.repository.SchemeRepository;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@ActiveProfiles("test")
class SchemeRepositoryTest {

    @Autowired
    private SchemeRepository schemes;

    @Autowired
    private EntityManager entityManager;

    @Test
    void publicQueriesNeverReturnDraftOrArchivedSchemes() {
        for (SchemeStatus status : SchemeStatus.values()) {
            save("Scheme " + status, status, null);
        }

        assertThat(schemes.findAllPublic())
                .extracting(Scheme::getStatus)
                .containsExactlyInAnyOrder(SchemeStatus.ACTIVE, SchemeStatus.EXPIRING_SOON);
    }

    @Test
    void publicLookupByIdHidesDraftAndArchivedSchemes() {
        Scheme draft = save("Draft scheme", SchemeStatus.DRAFT, null);
        Scheme archived = save("Archived scheme", SchemeStatus.ARCHIVED, null);
        Scheme active = save("Active scheme", SchemeStatus.ACTIVE, null);

        assertThat(schemes.findPublicById(draft.getId())).isEmpty();
        assertThat(schemes.findPublicById(archived.getId())).isEmpty();
        assertThat(schemes.findPublicById(active.getId())).isPresent();
    }

    @Test
    void nightlyJobOnlyChangesActiveSchemesWithNearDeadline() {
        LocalDate today = LocalDate.now();
        Scheme near = save("Near deadline", SchemeStatus.ACTIVE, today.plusDays(10));
        Scheme far = save("Far deadline", SchemeStatus.ACTIVE, today.plusDays(90));
        Scheme none = save("No deadline", SchemeStatus.ACTIVE, null);
        Scheme draft = save("Draft near deadline", SchemeStatus.DRAFT, today.plusDays(10));

        int updated = schemes.markExpiringSoon(today.plusDays(30));
        entityManager.flush();
        entityManager.clear();

        assertThat(updated).isEqualTo(1);
        assertThat(statusOf(near)).isEqualTo(SchemeStatus.EXPIRING_SOON);
        assertThat(statusOf(far)).isEqualTo(SchemeStatus.ACTIVE);
        assertThat(statusOf(none)).isEqualTo(SchemeStatus.ACTIVE);
        assertThat(statusOf(draft)).isEqualTo(SchemeStatus.DRAFT);
    }

    private SchemeStatus statusOf(Scheme scheme) {
        return schemes.findById(scheme.getId()).orElseThrow().getStatus();
    }

    private Scheme save(String name, SchemeStatus status, LocalDate deadline) {
        Scheme scheme = new Scheme();
        scheme.setName(name);
        scheme.setDescription("Test description");
        scheme.setCategory("Education");
        scheme.setStatus(status);
        scheme.setApplicationDeadline(deadline);
        return schemes.saveAndFlush(scheme);
    }
}