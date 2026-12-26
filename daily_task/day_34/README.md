# Day 34 – Integration Testing (Books API)

A Spring Boot Books API demonstrating:
- `@WebMvcTest` and MockMvc controller tests
- JSONPath assertions
- HTTP status tests: 200, 201, 400, 401, 403, 404
- Spring Security tests with `@WithMockUser`
- `@SpringBootTest` with a real MySQL database supplied by Testcontainers

## Requirements

- JDK 17 or newer
- Maven 3.9+
- Docker Desktop installed and running

No local MySQL installation, database, schema, or password setup is required for the Testcontainers test. Testcontainers starts a temporary MySQL container and supplies the connection details automatically.

## Run the tests

Open PowerShell in this project folder:

```powershell
mvn clean test
```

The first Testcontainers run may take longer because Docker needs to download the MySQL image.

## Test files

- `src/test/java/com/hcl/books/controller/BookControllerTest.java`
  - Tests HTTP 200, 201, 400, 401, 403 and 404 using MockMvc.
- `src/test/java/com/hcl/books/BookMySqlIntegrationTest.java`
  - Loads the complete Spring context and tests persistence against MySQL in Docker.

## Security rules used in this sample

- GET `/api/books/**`: any authenticated user
- POST `/api/books/**`: ADMIN role only
- Unauthenticated requests: 401
- Authenticated non-admin POST: 403

`@WithMockUser` supplies test authentication. It does not create or validate a JWT.

## Notes

- This is a standalone Day 34 practice project. It does not modify or depend on other daily-task folders.
- The integration test uses `@DynamicPropertySource` to pass the container's JDBC URL and credentials to Spring Boot.
