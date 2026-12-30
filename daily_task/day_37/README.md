# Day 37 — Structured Logging + Monitoring (Books API)

This is an **implementation add-on** for the existing Books API, not a replacement for the whole Books API project. It contains the files and configuration needed for structured JSON logging, correlation IDs, rolling log files, email masking, and Spring Boot Actuator.

## 1. Add the dependency

Add this dependency inside `<dependencies>` in your existing `pom.xml`:

```xml
<!-- JSON encoder for Logback -->
<dependency>
    <groupId>net.logstash.logback</groupId>
    <artifactId>logstash-logback-encoder</artifactId>
    <version>8.0</version>
</dependency>

<!-- Include this only if Actuator is not already present -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-actuator</artifactId>
</dependency>
```

Spring Boot normally provides SLF4J and Logback through its logging starter. Do not add a second logging implementation.

## 2. Copy the files

Copy the contents of `src/main/` into the matching locations in your Books API:

- `src/main/resources/logback-spring.xml`
- `src/main/java/com/hcl/books_api/config/CorrelationIdFilter.java`
- `src/main/java/com/hcl/books_api/health/CustomHealthIndicator.java`
- `src/main/java/com/hcl/books_api/util/EmailMasker.java`

If your existing package differs, update the `package` declarations accordingly.

## 3. Add the Actuator properties

Merge `application.properties` from this package into your existing `src/main/resources/application.properties`. Do not replace your existing database, security, or application settings.

## 4. Run and verify (PowerShell)

From the Books API project root:

```powershell
.\mvnw.cmd clean test
```

If the project does not contain Maven Wrapper, use:

```powershell
mvn clean test
```

Start the application using your existing run command, then test:

```powershell
Invoke-RestMethod http://localhost:8080/actuator/health
Invoke-RestMethod http://localhost:8080/actuator/info
Invoke-RestMethod http://localhost:8080/actuator/metrics
```

Send a request with a correlation ID:

```powershell
Invoke-WebRequest -Uri "http://localhost:8080/actuator/health" -Headers @{"X-Correlation-ID"="DAY37-TEST-001"}
```

The response should include the `X-Correlation-ID` header. The same ID should appear in JSON logs generated while handling that request.

Log files are written under the `logs` folder:
- `logs/books-api.json`
- Rolled files matching `logs/archived/books-api.*.json.gz`

## 5. Important integration notes

- The filter accepts an incoming `X-Correlation-ID` only if it contains safe characters and is at most 128 characters. Otherwise, it generates a UUID.
- In a multi-service system, propagate the same header to downstream services. Each service should establish and clear its own MDC context.
- The custom health indicator in this starter package reports that the Books API process is running. Replace its placeholder check with a real dependency check if you need to monitor a database or external service.
- The sample `application.properties` exposes only `health`, `info`, and `metrics`. Your existing Spring Security configuration may still require authorization for these endpoints.
- Never log passwords, JWTs, API keys, database credentials, payment details, or unnecessary personal information. Masking is not a reason to log an email when it is not needed.
- The JSON encoder is an extra dependency. If Maven cannot resolve it, check your network and Maven repository configuration.

## 6. Expected outcome

- Logs are emitted as JSON to the console and to a rolling file.
- Each HTTP request receives a correlation ID.
- The correlation ID is included in log records through MDC.
- Email masking helper converts `baavana@gmail.com` to `b******@gmail.com`.
- `/actuator/health`, `/actuator/info`, and `/actuator/metrics` are available subject to your security configuration.
- `/actuator/health` should report `UP` when the application is running and its configured health checks pass.
