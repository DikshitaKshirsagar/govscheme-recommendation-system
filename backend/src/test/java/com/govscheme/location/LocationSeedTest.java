package com.govscheme.location;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
class LocationSeedTest {

    @Autowired
    private JdbcTemplate jdbc;

    private int count(String sql, Object... args) {
        return jdbc.queryForObject(sql, Integer.class, args);
    }

    @Test
    void seedsMaharashtraWith36Districts() {
        assertThat(count("SELECT COUNT(*) FROM states")).isEqualTo(1);
        assertThat(count("SELECT COUNT(*) FROM districts")).isEqualTo(36);
    }

    @Test
    void seedsAllTalukas() {
        assertThat(count("SELECT COUNT(*) FROM talukas")).isEqualTo(360);
        assertThat(talukasOf("Pune")).isEqualTo(16);
        assertThat(talukasOf("Mumbai Suburban")).isEqualTo(3);
    }

    @Test
    void onlyMumbaiCityHasNoTalukas() {
        int districtsWithoutTalukas = count(
                "SELECT COUNT(*) FROM districts d WHERE NOT EXISTS "
                        + "(SELECT 1 FROM talukas t WHERE t.district_id = d.id)");
        assertThat(districtsWithoutTalukas).isEqualTo(1);
        assertThat(talukasOf("Mumbai")).isZero();
    }

    private int talukasOf(String district) {
        return count("SELECT COUNT(*) FROM talukas t JOIN districts d ON d.id = t.district_id WHERE d.name = ?",
                district);
    }
}