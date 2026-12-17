# Day 28 — Validation & Error Handling

Spring Boot Books API using Bean Validation, a custom `@ValidIsbn` constraint, and a global `@RestControllerAdvice` that returns `ProblemDetail` responses.

## Requirements
- Java 21
- Maven
- Spring Boot 4.1.3

## Run
```powershell
mvn spring-boot:run
```
Base URL: `http://localhost:8080/api/books`

## Endpoints
| Method | URL | Purpose |
|---|---|---|
| POST | `/api/books` | Create a book |
| GET | `/api/books` | List books |
| GET | `/api/books/{id}` | Get one book |
| PUT | `/api/books/{id}` | Update a book |
| DELETE | `/api/books/{id}` | Delete a book |
| GET | `/api/books/search?title=Java` | Search by title |

## Valid request body
```json
{
  "title": "Clean Code",
  "author": "Robert C. Martin",
  "price": 599.00,
  "isbn": "9780132350884"
}
```

## Invalid request body
```json
{
  "title": "",
  "author": "A",
  "price": -10,
  "isbn": "12345"
}
```

## Example validation error response (HTTP 400)
```json
{
  "type": "https://api.example.com/problems/validation-error",
  "title": "Validation failed",
  "status": 400,
  "detail": "One or more request fields contain invalid values.",
  "instance": "/api/books",
  "fieldErrors": [
    { "field": "title", "message": "Title is required" },
    { "field": "author", "message": "Author must contain 2 to 80 characters" },
    { "field": "price", "message": "Price must be greater than zero" },
    { "field": "isbn", "message": "ISBN must be a valid ISBN-10 or ISBN-13 (hyphens and spaces are allowed)" }
  ]
}
```

## Validation included
- `@NotBlank` and `@Size` for title and author
- `@DecimalMin` for a positive price
- `@NotBlank` plus custom `@ValidIsbn` for ISBN-10 / ISBN-13 checksum validation
- `@Valid` on POST and PUT request bodies
- Global handlers for validation errors (400), missing books (404), and unexpected errors (500)

The API uses an in-memory `LinkedHashMap`, matching the earlier Books API exercise. Data resets when the application restarts.
