# Assignment 9 — Logging and Monitoring

A runnable Spring Boot example covering all five assignment requirements:
1. SLF4J logging in a Spring Boot application.
2. Appropriate log levels for startup, validation failure and service failure.
3. Request/correlation ID in diagnostic logs.
4. Avoid passwords, tokens and unnecessary personal information in logs.
5. Production monitoring checklist for availability, latency, errors and resource use.

## Technology
- Java 17, Spring Boot 3.5.0, Maven
- Spring Web, Spring Boot Actuator, Jakarta Bean Validation
- SLF4J API with Logback implementation (provided by Spring Boot's default logging starter)

No separate SLF4J dependency is needed for this standard Spring Boot setup.

## Run on Windows PowerShell
Open PowerShell in this project folder:

```powershell
java -version
mvn -version
mvn clean test
mvn spring-boot:run
```

Application URL: `http://localhost:8080`.

## Test the implementation

### Basic endpoint and INFO log
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/hello"
```

### Successful POST request
```powershell
$body = @{ name = "Demo User" } | ConvertTo-Json
Invoke-RestMethod -Uri "http://localhost:8080/api/demo" -Method Post -ContentType "application/json" -Body $body
```

### Validation failure (WARN)
```powershell
$body = @{ name = "" } | ConvertTo-Json
try {
  Invoke-RestMethod -Uri "http://localhost:8080/api/demo" -Method Post -ContentType "application/json" -Body $body
} catch { $_.Exception.Response.StatusCode }
```

### Simulated service failure (ERROR)
```powershell
try {
  Invoke-RestMethod -Uri "http://localhost:8080/api/demo/failure"
} catch { $_.Exception.Response.StatusCode }
```
This endpoint exists only to demonstrate error logging. Do not retain a public failure-simulation endpoint in production.

### Correlation ID
```powershell
$response = Invoke-WebRequest -Uri "http://localhost:8080/api/hello" -Headers @{"X-Correlation-ID" = "TEST-101"}
$response.Headers["X-Correlation-ID"]
```
The response header and log line should contain `TEST-101`. If the header is missing or unsafe, a UUID is generated. The filter removes the MDC value in `finally` because servlet threads are reused.

### Actuator endpoints
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/actuator/health"
Invoke-RestMethod -Uri "http://localhost:8080/actuator/info"
Invoke-RestMethod -Uri "http://localhost:8080/actuator/metrics"
```
Only health, info and metrics are exposed in this demo. Secure monitoring endpoints and restrict access in production.

## Log-level decisions
| Event | Level | Reason |
|---|---|---|
| Application startup | INFO | Normal lifecycle event |
| Successful request | INFO | Useful operational event |
| Detailed troubleshooting | DEBUG | Diagnostic detail; enable selectively |
| Invalid request | WARN | Rejected input, usually recoverable |
| Service operation failure | ERROR | Operation failed and needs investigation |
| Very detailed execution trace | TRACE | Highly verbose diagnostics |

Routine client validation failures may be INFO or DEBUG in high-volume systems to avoid warning noise.

## Correlation ID design
`CorrelationIdFilter` reads `X-Correlation-ID`, accepts only 1–64 characters matching `[A-Za-z0-9._-]`, otherwise generates a UUID. It stores the ID in SLF4J MDC, returns it in the response header, and clears it after request processing. `logback-spring.xml` prints it using `%X{correlationId}`. For microservices, propagate a validated ID between services using the gateway/client HTTP interceptors.

## Sensitive-information review
Never log passwords, password hashes, credentials, JWTs, refresh tokens, API keys, Authorization headers, payment details, full request bodies containing private data, or unnecessary personal information. Prefer safe event descriptions and internal identifiers. Restrict log access, set retention limits, and sanitize untrusted values to prevent log injection. Never log secrets even at DEBUG or TRACE.

## Production monitoring checklist

### Availability
- [ ] Health endpoint is checked by an uptime monitor.
- [ ] Application uptime and restart frequency are tracked.
- [ ] Critical dependencies (database, broker, external APIs) are monitored.
- [ ] Alerts exist for unavailable instances.

### Latency
- [ ] API response time is measured.
- [ ] p95/p99 latency is reviewed, not only average latency.
- [ ] Slow endpoints and database queries are identified.
- [ ] Alerts are configured for agreed latency thresholds.

### Errors
- [ ] HTTP 4xx and 5xx rates are tracked separately.
- [ ] Exception counts and service failures are monitored.
- [ ] Logs include correlation IDs.
- [ ] Alerts exist for sudden error-rate increases.

### Resource use
- [ ] CPU usage is monitored.
- [ ] JVM heap and memory usage are monitored.
- [ ] Garbage collection behaviour is reviewed.
- [ ] Disk space and log growth are monitored.
- [ ] Database connection pool usage is monitored.
- [ ] Thread usage is monitored.

### Operational and security checks
- [ ] Actuator endpoints are protected and not unnecessarily exposed.
- [ ] Logs have access controls and retention limits.
- [ ] Passwords, tokens and unnecessary personal information are absent.
- [ ] Alerts have an owner and escalation procedure.

## Project structure
```text
assignment-9-logging-monitoring/
├── pom.xml
├── README.md
└── src/
    ├── main/java/com/example/assignment9/
    │   ├── Assignment9Application.java
    │   ├── controller/LoggingController.java
    │   ├── dto/DemoRequest.java
    │   ├── exception/ApiExceptionHandler.java
    │   ├── filter/CorrelationIdFilter.java
    │   └── service/DemoService.java
    ├── main/resources/
    │   ├── application.properties
    │   └── logback-spring.xml
    └── test/java/com/example/assignment9/CorrelationIdFilterTest.java
```

## Assignment mapping
| Requirement | Implementation |
|---|---|
| SLF4J logging | Application, controller and service loggers |
| Appropriate log levels | INFO, WARN and ERROR examples |
| Correlation ID | `CorrelationIdFilter` + MDC + Logback pattern |
| Remove sensitive information | Safe logging examples and review guidance |
| Production monitoring | Actuator configuration and checklist in this README |
