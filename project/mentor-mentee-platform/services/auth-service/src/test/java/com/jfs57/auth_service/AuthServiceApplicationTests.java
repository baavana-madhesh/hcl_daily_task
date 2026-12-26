
package com.jfs57.auth_service;

import com.jfs57.auth_service.dto.LoginRequest;
import com.jfs57.auth_service.dto.LoginResponse;
import com.jfs57.auth_service.dto.RegisterRequest;
import com.jfs57.auth_service.dto.RegisterResponse;
import com.jfs57.auth_service.entity.Role;
import com.jfs57.auth_service.entity.User;
import com.jfs57.auth_service.exception.DuplicateEmailException;
import com.jfs57.auth_service.exception.InvalidRegistrationRoleException;
import com.jfs57.auth_service.repository.UserRepository;
import com.jfs57.auth_service.service.AuthService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class AuthServiceApplicationTests {

    @Autowired
    private AuthService authService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;


    // 1. Application context loads successfully

    @Test
    void contextLoads() {
        assertNotNull(authService);
        assertNotNull(userRepository);
    }


    // 2. Initial ADMIN is created

    @Test
    void shouldCreateInitialAdmin() {

        User admin = userRepository.findByEmail("admin@test.com")
                .orElseThrow();

        assertEquals(Role.ADMIN, admin.getRole());
        assertEquals("Test Admin", admin.getName());
    }


    // 3. Initial ADMIN password is encoded

    @Test
    void shouldEncodeInitialAdminPassword() {

        User admin = userRepository.findByEmail("admin@test.com")
                .orElseThrow();

        assertNotEquals("TestAdminPassword123", admin.getPassword());

        assertTrue(passwordEncoder.matches(
                "TestAdminPassword123",
                admin.getPassword()
        ));
    }


    // 4. MENTEE registration saves user into database

    @Test
    void shouldRegisterMenteeSuccessfully() {

        RegisterRequest request = new RegisterRequest(
                "Test Mentee",
                "mentee1@test.com",
                "MenteePassword123",
                Role.MENTEE
        );

        RegisterResponse response = authService.register(request);

        User savedUser = userRepository.findByEmail("mentee1@test.com")
                .orElseThrow();

        assertEquals(response.userId(), savedUser.getUserId());
        assertEquals(Role.MENTEE, savedUser.getRole());

        assertTrue(passwordEncoder.matches(
                "MenteePassword123",
                savedUser.getPassword()
        ));
    }


    // 5. MENTOR registration saves user into database

    @Test
    void shouldRegisterMentorSuccessfully() {

        RegisterRequest request = new RegisterRequest(
                "Test Mentor",
                "mentor1@test.com",
                "MentorPassword123",
                Role.MENTOR
        );

        RegisterResponse response = authService.register(request);

        User savedUser = userRepository.findByEmail("mentor1@test.com")
                .orElseThrow();

        assertEquals(response.userId(), savedUser.getUserId());
        assertEquals(Role.MENTOR, savedUser.getRole());
    }


    // 6. Duplicate email registration is rejected

    @Test
    void shouldRejectDuplicateEmail() {

        RegisterRequest firstRequest = new RegisterRequest(
                "First User",
                "duplicate@test.com",
                "Password123",
                Role.MENTEE
        );

        authService.register(firstRequest);

        RegisterRequest secondRequest = new RegisterRequest(
                "Second User",
                "duplicate@test.com",
                "Password456",
                Role.MENTOR
        );

        assertThrows(
                DuplicateEmailException.class,
                () -> authService.register(secondRequest)
        );
    }


    // 7. Public ADMIN registration is rejected

    @Test
    void shouldRejectPublicAdminRegistration() {

        RegisterRequest request = new RegisterRequest(
                "Unauthorized Admin",
                "unauthorized@test.com",
                "Password123",
                Role.ADMIN
        );

        assertThrows(
                InvalidRegistrationRoleException.class,
                () -> authService.register(request)
        );

        assertFalse(userRepository.existsByEmail("unauthorized@test.com"));
    }


    // 8. Login works with registered user

    @Test
    void shouldLoginSuccessfully() {

        RegisterRequest registerRequest = new RegisterRequest(
                "Login User",
                "login@test.com",
                "LoginPassword123",
                Role.MENTEE
        );

        authService.register(registerRequest);

        LoginRequest loginRequest = new LoginRequest(
                "login@test.com",
                "LoginPassword123"
        );

        LoginResponse response = authService.login(loginRequest);

        assertNotNull(response.accessToken());
        assertEquals("Bearer", response.tokenType());
        assertEquals("login@test.com", response.email());
        assertEquals(Role.MENTEE, response.role());
    }
}
