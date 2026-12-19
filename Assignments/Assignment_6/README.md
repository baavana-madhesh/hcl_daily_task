# Student Management REST API

## Project Overview

The Student Management REST API is a Spring Boot application that allows users to create, retrieve, update and delete student records. It uses MySQL as the database and follows a layered architecture to separate responsibilities.

## Technologies Used

- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- MySQL
- Bean Validation
- OpenAPI / Swagger UI
- Maven

## Architecture

The application follows a layered architecture:

1. **Controller Layer:** Handles HTTP requests and sends responses. It exposes GET, POST, PUT, PATCH and DELETE endpoints.
2. **Service Layer:** Contains business logic and coordinates operations between the controller and repository.
3. **Repository Layer:** Uses Spring Data JPA to perform database operations.
4. **Entity Layer:** Represents the Student database table.
5. **DTO Layer:** Separates incoming request data and outgoing response data from the database entity.
6. **Exception Layer:** Handles errors centrally and returns consistent JSON error responses.
7. **Configuration Layer:** Configures API documentation using OpenAPI.

## Implemented Features

- Create a student record.
- Retrieve all student records.
- Retrieve a student by ID.
- Replace student details using PUT.
- Partially update student details using PATCH.
- Delete a student record.
- Validate incoming data using Bean Validation.
- Handle missing records and validation errors centrally using `@RestControllerAdvice`.
- Generate interactive API documentation using Swagger UI.

## Database

The application uses MySQL database `student_management_db` and stores student information such as ID, name, email, department and age.

## Conclusion

The project demonstrates REST API development using Spring Boot, layered architecture, database integration, request validation, centralized exception handling and API documentation.
