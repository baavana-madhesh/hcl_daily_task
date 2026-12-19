# Assignment 7 — Spring Security and JWT

A runnable Spring Boot REST API demonstrating JWT access-token authentication, ADMIN/STUDENT role authorization, refresh-token rotation, and a security review.

## Requirements

- JDK 17+
- Maven 3.6+
- MySQL 8+
- Postman (recommended)

## Run

1. Start MySQL.
2. The application creates `assignment7_db` automatically if the configured MySQL user has permission.
3. From this folder run:

   ```powershell
   mvn spring-boot:run
   ```

4. Default connection: `localhost:3306`, username `root`, blank password. Override with environment variables if needed:

   ```powershell
   $env:DB_USERNAME="root"
   $env:DB_PASSWORD="your_mysql_password"
   mvn spring-boot:run
   ```

For a real deployment, provide a new strong Base64-encoded JWT secret through `JWT_SECRET`; never use the sample development key.

## Demo users

| Role | Username | Password |
|---|---|---|
| ADMIN | admin@example.com | Admin@123 |
| STUDENT | student@example.com | Student@123 |

These credentials are for local learning only. Change or remove them before deployment. Public registration always creates STUDENT; it cannot create an ADMIN.

## Endpoints

| Method | URL | Access |
|---|---|---|
| POST | `/api/auth/register` | Public; creates STUDENT |
| POST | `/api/auth/login` | Public |
| POST | `/api/auth/refresh` | Public; requires valid refresh token |
| POST | `/api/auth/logout` | Public; revokes supplied refresh token |
| GET | `/api/books` | ADMIN or STUDENT |
| GET | `/api/books/{id}` | ADMIN or STUDENT |
| POST | `/api/books` | ADMIN |
| PUT | `/api/books/{id}` | ADMIN |
| DELETE | `/api/books/{id}` | ADMIN |

## Postman walkthrough

Base URL: `http://localhost:8080`

### 1. Login as STUDENT

`POST /api/auth/login`

```json
{
  "username": "student@example.com",
  "password": "Student@123"
}
```

Copy `accessToken` and `refreshToken` from the response.

### 2. Call a protected endpoint

`GET /api/books`

Header:

```text
Authorization: Bearer <STUDENT_ACCESS_TOKEN>
```

Expected: `200 OK`.

### 3. Try an ADMIN-only endpoint as STUDENT

`POST /api/books`

Header: `Authorization: Bearer <STUDENT_ACCESS_TOKEN>`

Body:

```json
{
  "title": "Spring Security in Action",
  "author": "Laurentiu Spilca"
}
```

Expected: `403 Forbidden`.

### 4. Login as ADMIN and create a book

Use `admin@example.com` / `Admin@123`. Send the same POST request with the ADMIN access token.

Expected: `201 Created`.

### 5. Refresh the access token

`POST /api/auth/refresh`

```json
{
  "refreshToken": "<REFRESH_TOKEN>"
}
```

Expected: new access and refresh tokens. The old refresh token is revoked (rotation).

### 6. Logout

`POST /api/auth/logout`

```json
{
  "refreshToken": "<CURRENT_REFRESH_TOKEN>"
}
```

The refresh token is revoked. Already-issued access JWTs remain valid until their short expiry; this is a normal stateless-JWT tradeoff.

## Assignment answers

### 1. Login-to-protected-request flow

```text
Client
  |
  | POST /api/auth/login (username + password)
  v
AuthController
  |
  v
AuthenticationManager
  |
  v
UserDetailsService + PasswordEncoder (verify stored BCrypt hash)
  |
  | credentials valid
  v
JwtService creates signed access JWT + random refresh token
  |
  v
Client stores tokens securely
  |
  | GET /api/books
  | Authorization: Bearer <access JWT>
  v
JwtAuthenticationFilter
  |
  | verify signature + expiry; load user and authorities
  v
SecurityContextHolder
  |
  v
Authorization rules check role
  |                         |
  | allowed                 | denied
  v                         v
Controller / 200            403 Forbidden

Missing/invalid/expired authentication -> 401 Unauthorized
```

The JWT has three Base64URL-encoded parts: `header.payload.signature`. The payload is readable; it is not encrypted. The signature detects tampering and confirms that the token was signed by a trusted key.

### 2. Public and protected endpoints

Public endpoints are login, registration and refresh. Book read endpoints require ADMIN or STUDENT. Book create/update/delete endpoints require ADMIN. Any other endpoint requires authentication by default.

### 3. Role-based authorization

Spring Security authorities are `ROLE_ADMIN` and `ROLE_STUDENT`. `hasRole("ADMIN")` checks for `ROLE_ADMIN`; `hasAnyRole("ADMIN", "STUDENT")` allows either role. Registration assigns STUDENT only. ADMIN is seeded for local demonstration and must be provisioned securely in production.

### 4. Expiry, signature validation and refresh-token risks

- **Expiry:** The access token expires after five minutes. The server rejects expired JWTs. Short expiry limits the useful lifetime of a stolen access token.
- **Signature validation:** The server verifies the JWT signature using its secret key before trusting claims. A changed payload invalidates the signature. JWT payloads are encoded, not encrypted; do not put passwords or secrets in them.
- **Refresh-token risks:** Theft can let an attacker obtain new access tokens; long validity increases exposure; replay can reuse a stolen token; insecure storage exposes tokens; missing revocation makes logout ineffective.
- **Controls in this sample:** Refresh tokens are random opaque values, only SHA-256 hashes are stored, refresh rotates/revokes the old token, and logout revokes the supplied refresh token. Production systems should additionally consider device/session tracking, reuse detection, rate limiting, secure storage (for browser apps, carefully configured HttpOnly/Secure/SameSite cookies), HTTPS, and key rotation.

### 5. Security configuration review — weaknesses in an insecure example

The following example is intentionally insecure:

```java
http
    .csrf(csrf -> csrf.disable())
    .authorizeHttpRequests(auth -> auth
        .anyRequest().permitAll()
    )
    .httpBasic(Customizer.withDefaults());
```

Possible weaknesses/missing controls:

1. `permitAll()` exposes every endpoint, including sensitive operations.
2. No role-based authorization separates ADMIN and STUDENT.
3. No JWT filter validates Bearer tokens.
4. No explicit token signature validation.
5. No explicit expiry validation.
6. No stateless session policy; server sessions may be used by default.
7. HTTP Basic is enabled unnecessarily for a JWT-only API.
8. No consistent 401 and 403 error handling.
9. No refresh-token rotation or revocation design.
10. No visible rate limiting or login abuse protection.

CSRF should not be disabled blindly: it is generally appropriate for a stateless API that authenticates only through explicitly supplied Authorization Bearer headers, but cookie-based authentication needs CSRF protection or equivalent safeguards.

## Important implementation notes

- This is an educational baseline, not a production-ready identity platform.
- The access-token lifetime is configured as five minutes in `application.properties`.
- The refresh endpoint issues a new access token and rotates the refresh token.
- Logout revokes refresh tokens; stateless access tokens remain valid until expiry unless a denylist/version-check mechanism is added.
- Add rate limiting, audit logging, HTTPS, secret management, robust validation, and integration tests before production use.
- The sample development signing key and seeded credentials must never be used in production.
