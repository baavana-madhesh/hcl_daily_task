
package com.jfs57.auth_service.service;
import com.jfs57.auth_service.dto.LoginRequest;
import com.jfs57.auth_service.dto.LoginResponse;
import com.jfs57.auth_service.exception.InvalidCredentialsException;
import com.jfs57.auth_service.dto.RegisterRequest;
import com.jfs57.auth_service.dto.RegisterResponse;
import com.jfs57.auth_service.dto.UserPageResponse;
import com.jfs57.auth_service.dto.UserSummaryResponse;
import com.jfs57.auth_service.entity.Role;
import com.jfs57.auth_service.entity.User;
import com.jfs57.auth_service.exception.DuplicateEmailException;
import com.jfs57.auth_service.exception.InvalidRegistrationRoleException;
import com.jfs57.auth_service.repository.UserRepository;
import com.jfs57.auth_service.security.JwtService;
import com.jfs57.auth_service.exception.InvalidCredentialsException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import com.jfs57.auth_service.dto.CreateAdminRequest;
import com.jfs57.auth_service.dto.CreateAdminResponse;
import com.jfs57.auth_service.dto.UserPageResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import java.util.List;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.jfs57.auth_service.dto.UserSummaryResponse;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.*;

class AuthServiceTest {

    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder;
    private JwtService jwtService;

    private AuthService authService;

    @BeforeEach
    void setUp() {

        userRepository = mock(UserRepository.class);
        passwordEncoder = mock(PasswordEncoder.class);
        jwtService = mock(JwtService.class);

        authService = new AuthService(
                userRepository,
                passwordEncoder,
                jwtService
        );
    }

    @Test
    void shouldRegisterMenteeSuccessfully() {

        RegisterRequest request = new RegisterRequest(
                "Baavana",
                "baavana@example.com",
                "Password123",
                Role.MENTEE
        );

        when(userRepository.existsByEmail("baavana@example.com"))
                .thenReturn(false);

        when(passwordEncoder.encode("Password123"))
                .thenReturn("encodedPassword");

        when(userRepository.save(any(User.class)))
                .thenAnswer(invocation -> {
                    User user = invocation.getArgument(0);
                    return user;
                });

        RegisterResponse response = authService.register(request);

        assertEquals("Baavana", response.name());
        assertEquals("baavana@example.com", response.email());
        assertEquals(Role.MENTEE, response.role());

        verify(userRepository).save(any(User.class));
    }

    @Test
    void shouldRegisterMentorSuccessfully() {

        RegisterRequest request = new RegisterRequest(
                "Arun",
                "arun@example.com",
                "Password123",
                Role.MENTOR
        );

        when(userRepository.existsByEmail("arun@example.com"))
                .thenReturn(false);

        when(passwordEncoder.encode("Password123"))
                .thenReturn("encodedPassword");

        when(userRepository.save(any(User.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        RegisterResponse response = authService.register(request);

        assertEquals(Role.MENTOR, response.role());

        verify(userRepository).save(any(User.class));
    }

    @Test
    void shouldRejectPublicAdminRegistration() {

        RegisterRequest request = new RegisterRequest(
                "Admin",
                "admin@example.com",
                "Password123",
                Role.ADMIN
        );

        assertThrows(
                InvalidRegistrationRoleException.class,
                () -> authService.register(request)
        );

        verify(userRepository, never()).save(any(User.class));
    }

    @Test
    void shouldRejectDuplicateEmail() {

        RegisterRequest request = new RegisterRequest(
                "Baavana",
                "baavana@example.com",
                "Password123",
                Role.MENTEE
        );

        when(userRepository.existsByEmail("baavana@example.com"))
                .thenReturn(true);

        assertThrows(
                DuplicateEmailException.class,
                () -> authService.register(request)
        );

        verify(userRepository, never()).save(any(User.class));
    }

    @Test
    void shouldEncodePasswordBeforeSaving() {

        RegisterRequest request = new RegisterRequest(
                "Divya",
                "divya@example.com",
                "Password123",
                Role.MENTEE
        );

        when(userRepository.existsByEmail("divya@example.com"))
                .thenReturn(false);

        when(passwordEncoder.encode("Password123"))
                .thenReturn("encodedPassword");

        when(userRepository.save(any(User.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        authService.register(request);

        verify(passwordEncoder).encode("Password123");

        verify(userRepository).save(argThat(user ->
                user.getPassword().equals("encodedPassword")
        ));
    }
    @Test
void shouldLoginSuccessfully() {

    LoginRequest request = new LoginRequest(
            "baavana@example.com",
            "Password123"
    );

    User user = new User();
    user.setName("Baavana");
    user.setEmail("baavana@example.com");
    user.setPassword("encodedPassword");
    user.setRole(Role.MENTEE);

    when(userRepository.findByEmail("baavana@example.com"))
            .thenReturn(Optional.of(user));

    when(passwordEncoder.matches("Password123", "encodedPassword"))
            .thenReturn(true);

    when(jwtService.generateToken(user))
            .thenReturn("mock-jwt-token");

    LoginResponse response = authService.login(request);

    assertEquals("Baavana", response.name());
    assertEquals("baavana@example.com", response.email());
    assertEquals(Role.MENTEE, response.role());
    assertEquals("mock-jwt-token", response.accessToken());

    verify(jwtService).generateToken(user);
}
@Test
void shouldRejectLoginWhenEmailDoesNotExist() {

    LoginRequest request = new LoginRequest(
            "unknown@example.com",
            "Password123"
    );

    when(userRepository.findByEmail("unknown@example.com"))
            .thenReturn(Optional.empty());

    assertThrows(
            InvalidCredentialsException.class,
            () -> authService.login(request)
    );

    verify(passwordEncoder, never()).matches(any(), any());

    verify(jwtService, never()).generateToken(any());
}
@Test
void shouldRejectLoginWhenPasswordIsIncorrect() {

    LoginRequest request = new LoginRequest(
            "baavana@example.com",
            "WrongPassword"
    );

    User user = new User();
    user.setEmail("baavana@example.com");
    user.setPassword("encodedPassword");

    when(userRepository.findByEmail("baavana@example.com"))
            .thenReturn(Optional.of(user));

    when(passwordEncoder.matches("WrongPassword", "encodedPassword"))
            .thenReturn(false);

    assertThrows(
            InvalidCredentialsException.class,
            () -> authService.login(request)
    );

    verify(jwtService, never()).generateToken(any());
}
@Test
void shouldCreateAdminSuccessfully() {

    CreateAdminRequest request = new CreateAdminRequest(
            "New Admin",
            "newadmin@example.com",
            "Password123"
    );

    when(userRepository.existsByEmail("newadmin@example.com"))
            .thenReturn(false);

    when(passwordEncoder.encode("Password123"))
            .thenReturn("encodedPassword");

    when(userRepository.save(any(User.class)))
            .thenAnswer(invocation -> invocation.getArgument(0));

    CreateAdminResponse response = authService.createAdmin(request);

    assertEquals("New Admin", response.name());
    assertEquals("newadmin@example.com", response.email());
    assertEquals(Role.ADMIN, response.role());
    assertEquals("ADMIN created successfully", response.message());

    verify(userRepository).save(any(User.class));
}
@Test
void shouldRejectAdminCreationWhenEmailAlreadyExists() {

    CreateAdminRequest request = new CreateAdminRequest(
            "New Admin",
            "existing@example.com",
            "Password123"
    );

    when(userRepository.existsByEmail("existing@example.com"))
            .thenReturn(true);

    assertThrows(
            DuplicateEmailException.class,
            () -> authService.createAdmin(request)
    );

    verify(passwordEncoder, never()).encode(any());

    verify(userRepository, never()).save(any(User.class));
}
@Test
void shouldEncodeAdminPasswordBeforeSaving() {

    CreateAdminRequest request = new CreateAdminRequest(
            "New Admin",
            "admin2@example.com",
            "Password123"
    );

    when(userRepository.existsByEmail("admin2@example.com"))
            .thenReturn(false);

    when(passwordEncoder.encode("Password123"))
            .thenReturn("encodedPassword");

    when(userRepository.save(any(User.class)))
            .thenAnswer(invocation -> invocation.getArgument(0));

    authService.createAdmin(request);

    verify(passwordEncoder).encode("Password123");

    verify(userRepository).save(argThat(user ->
            user.getPassword().equals("encodedPassword")
                    && user.getRole() == Role.ADMIN
    ));
}
@Test
void shouldReturnPaginatedUsersSuccessfully() {

    User user1 = new User();
    user1.setName("Arun");
    user1.setEmail("arun@example.com");
    user1.setRole(Role.MENTEE);

    User user2 = new User();
    user2.setName("Bala");
    user2.setEmail("bala@example.com");
    user2.setRole(Role.MENTOR);

    List<User> users = List.of(user1, user2);

    Page<User> userPage = new PageImpl<>(
            users,
            PageRequest.of(0, 2),
            3
    );

    when(userRepository.findAll(any(Pageable.class)))
            .thenReturn(userPage);

    UserPageResponse response =
            authService.getAllUsers(0, 2, "name", "asc");

    assertEquals(2, response.users().size());
    assertEquals(0, response.currentPage());
    assertEquals(2, response.pageSize());
    assertEquals(3, response.totalElements());
    assertEquals(2, response.totalPages());
    assertFalse(response.last());
}
@Test
void shouldRejectNegativePageNumber() {

    assertThrows(IllegalArgumentException.class, () ->
            authService.getAllUsers(-1, 2, "name", "asc")
    );

    verify(userRepository, never()).findAll(any(Pageable.class));
}
@Test
void shouldRejectZeroPageSize() {

    assertThrows(IllegalArgumentException.class, () ->
            authService.getAllUsers(0, 0, "name", "asc")
    );

    verify(userRepository, never()).findAll(any(Pageable.class));
}
@Test
void shouldRejectPageSizeGreaterThan100() {

    assertThrows(IllegalArgumentException.class, () ->
            authService.getAllUsers(0, 101, "name", "asc")
    );

    verify(userRepository, never()).findAll(any(Pageable.class));
}
@Test
void shouldRejectInvalidSortField() {

    assertThrows(IllegalArgumentException.class, () ->
            authService.getAllUsers(0, 10, "password", "asc")
    );

    verify(userRepository, never()).findAll(any(Pageable.class));
}
@Test
void shouldRejectInvalidSortDirection() {

    assertThrows(IllegalArgumentException.class, () ->
            authService.getAllUsers(0, 10, "name", "random")
    );

    verify(userRepository, never()).findAll(any(Pageable.class));
}
@Test
void shouldReturnSafeUserDetailsWithoutPassword() {

    User user = new User();
    user.setName("Arun");
    user.setEmail("arun@example.com");
    user.setRole(Role.MENTEE);

    Page<User> userPage = new PageImpl<>(
            List.of(user),
            PageRequest.of(0, 10),
            1
    );

    when(userRepository.findAll(any(Pageable.class)))
            .thenReturn(userPage);

    UserPageResponse response =
            authService.getAllUsers(0, 10, "name", "asc");

    UserSummaryResponse result = response.users().get(0);

    assertEquals("Arun", result.name());
    assertEquals("arun@example.com", result.email());
    assertEquals(Role.MENTEE, result.role());
}
}

