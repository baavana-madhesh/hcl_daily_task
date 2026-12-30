package com.hcl.books_api.health;

import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

@Component
public class CustomHealthIndicator implements HealthIndicator {

    @Override
    public Health health() {
        // Starter example: replace this with a real dependency/readiness check
        // if the Books API needs to verify an external service.
        return Health.up()
                .withDetail("booksApi", "Application is running")
                .build();
    }
}
