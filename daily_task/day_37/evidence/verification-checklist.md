# Day 37 Verification Checklist

- [ ] Add JSON encoder dependency to the existing `pom.xml`.
- [ ] Confirm Actuator dependency is present.
- [ ] Copy `logback-spring.xml` into `src/main/resources`.
- [ ] Copy `CorrelationIdFilter.java` into the matching package.
- [ ] Copy `CustomHealthIndicator.java` into the matching package.
- [ ] Copy `EmailMasker.java` into the matching package.
- [ ] Merge the Actuator properties without deleting existing settings.
- [ ] Run tests successfully.
- [ ] Start the Books API.
- [ ] Verify `/actuator/health` reports `UP`.
- [ ] Verify `/actuator/info` and `/actuator/metrics`.
- [ ] Send a request with `X-Correlation-ID` and confirm the response header.
- [ ] Confirm JSON logs contain `correlationId`.
- [ ] Confirm rolling log files are created after the configured threshold/time.
- [ ] Confirm no passwords, tokens, credentials, or unnecessary PII appear in logs.
