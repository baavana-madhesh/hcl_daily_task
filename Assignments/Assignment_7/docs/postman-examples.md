# Postman request examples

Set `baseUrl` to `http://localhost:8080`.

## Register a student
POST `{{baseUrl}}/api/auth/register`
```json
{"username":"newstudent@example.com","password":"NewStudent@123"}
```

## Login
POST `{{baseUrl}}/api/auth/login`
```json
{"username":"student@example.com","password":"Student@123"}
```

## List books (set Authorization: Bearer Token)
GET `{{baseUrl}}/api/books`

## Add book (ADMIN only)
POST `{{baseUrl}}/api/books`
```json
{"title":"Spring Security in Action","author":"Laurentiu Spilca"}
```

## Refresh
POST `{{baseUrl}}/api/auth/refresh`
```json
{"refreshToken":"paste-refresh-token"}
```

## Logout
POST `{{baseUrl}}/api/auth/logout`
```json
{"refreshToken":"paste-current-refresh-token"}
```
