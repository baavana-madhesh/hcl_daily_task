# Assignment 8 — Backend Testing and Code Quality

## What is included
- JUnit 5 unit tests for `GradeCalculator`.
- Parameterized boundary tests for marks `0, 49, 50, 74, 75, 100`.
- Mockito tests for `StudentService`, including repository stubbing and interaction verification.
- MockMvc controller tests for successful grade retrieval, student creation, and not-found handling.
- JaCoCo Maven configuration for HTML/XML coverage reports.
- H2 in-memory database; no MySQL database setup is required.

## Requirements
- JDK 17 or later (your JDK 22 is suitable).
- Maven 3.6+.

## Run tests (PowerShell)
From the folder containing `pom.xml`:

```powershell
mvn clean test
```

## Generate coverage report
```powershell
mvn clean verify
```

Open:
`target/site/jacoco/index.html`

The XML report is:
`target/site/jacoco/jacoco.xml`

## Run the application
```powershell
mvn spring-boot:run
```

Example endpoint:
- `GET http://localhost:8080/api/students/7/grade`
- `POST http://localhost:8080/api/students`
  with JSON body: `{"name":"Maya","marks":88}`

The application uses an in-memory H2 database. Data is cleared when the application stops.

## Coverage: what it means
JaCoCo measures which instructions, branches, lines, methods, and classes were executed by tests. It helps identify code that tests never reached.

Coverage does **not** prove that:
- assertions are meaningful or correct;
- every possible input or execution path is correct;
- the application is secure, performant, or defect-free;
- requirements are complete.

High coverage is useful evidence, not proof of quality.

## Code-quality scan
A SonarQube scan requires a running SonarQube server and a configured project token. No server or token is bundled in this assignment, so do not claim a SonarQube scan was completed unless you run one.

If SonarQube is available locally:
1. Start your SonarQube server.
2. Create a project and generate a token.
3. Run tests and coverage first: `mvn clean verify`.
4. Run the scanner using the server URL and token configured in your environment. Do not commit tokens to Git.

If no scanner/server is available, perform the manual review described in `QUALITY_SUMMARY.md`.

## Submission contents
Submit the `src/test` source files, Maven test output (`target/surefire-reports`), JaCoCo report (`target/site/jacoco`), and `QUALITY_SUMMARY.md`.
