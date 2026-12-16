package com.govscheme.scheme.service;

import com.govscheme.scheme.repository.SchemeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
public class SchemeStatusScheduler {

    private static final Logger log = LoggerFactory.getLogger(SchemeStatusScheduler.class);

    private final SchemeRepository schemes;
    private final int warningDays;

    public SchemeStatusScheduler(SchemeRepository schemes,
                                 @Value("${scheme.expiring-soon-days:30}") int warningDays) {
        this.schemes = schemes;
        this.warningDays = warningDays;
    }

    @Scheduled(cron = "0 0 1 * * *")
    @Transactional
    public void markExpiringSoon() {
        int updated = schemes.markExpiringSoon(LocalDate.now().plusDays(warningDays));
        log.info("Marked {} scheme(s) as EXPIRING_SOON", updated);
    }
}