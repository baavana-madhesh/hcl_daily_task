
package com.jfs57.auth_service.controller;
import com.jfs57.auth_service.dto.UserPageResponse;
import org.springframework.data.domain.Sort;
import com.jfs57.auth_service.dto.LoginRequest;
import com.jfs57.auth_service.dto.LoginResponse;
import com.jfs57.auth_service.dto.RegisterRequest;
import com.jfs57.auth_service.dto.RegisterResponse;
import com.jfs57.auth_service.service.AuthService;
import com.jfs57.auth_service.dto.AuthenticatedUserResponse;
import org.springframework.security.core.Authentication;
import java.util.List;
import com.jfs57.auth_service.dto.CreateAdminRequest;
import com.jfs57.auth_service.dto.CreateAdminResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    public AuthController(AuthService authService) {
        this.authService = authService;
    }
    @SecurityRequirements
    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> register(
            @Valid @RequestBody RegisterRequest request) {

        RegisterResponse response = authService.register(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
    @SecurityRequirements
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @Valid @RequestBody LoginRequest request) {

        LoginResponse response = authService.login(request);

        return ResponseEntity.ok(response);
    }
    @GetMapping("/me")
public ResponseEntity<AuthenticatedUserResponse> getCurrentUser(
        Authentication authentication) {

    AuthenticatedUserResponse response =
            new AuthenticatedUserResponse(
                    authentication.getName(),
                    authentication.getAuthorities()
                            .stream()
                            .map(authority -> authority.getAuthority())
                            .toList()
            );

    return ResponseEntity.ok(response);
}
@GetMapping("/admin-test")
@PreAuthorize("hasRole('ADMIN')")
public ResponseEntity<String> adminTest() {
    return ResponseEntity.ok("Welcome ADMIN! Access granted.");
}
@PostMapping("/admins")
@PreAuthorize("hasRole('ADMIN')")
public ResponseEntity<CreateAdminResponse> createAdmin(
        @Valid @RequestBody CreateAdminRequest request) {

    CreateAdminResponse response = authService.createAdmin(request);

    return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(response);
}
@GetMapping("/users")
@PreAuthorize("hasRole('ADMIN')")
public ResponseEntity<UserPageResponse> getAllUsers(

        @RequestParam(defaultValue = "0") int page,

        @RequestParam(defaultValue = "20") int size,

        @RequestParam(defaultValue = "userId") String sortBy,

        @RequestParam(defaultValue = "asc") String direction) {

    UserPageResponse response = authService.getAllUsers(
            page,
            size,
            sortBy,
            direction
    );

    return ResponseEntity.ok(response);
}
}
