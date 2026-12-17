
package com.jfs57.auth_service.service;
import com.jfs57.auth_service.exception.DuplicateEmailException;
import com.jfs57.auth_service.exception.InvalidCredentialsException;
import com.jfs57.auth_service.exception.InvalidRegistrationRoleException;
import com.jfs57.auth_service.dto.LoginRequest;
import com.jfs57.auth_service.dto.LoginResponse;
import com.jfs57.auth_service.dto.RegisterRequest;
import com.jfs57.auth_service.dto.RegisterResponse;
import com.jfs57.auth_service.entity.Role;
import com.jfs57.auth_service.entity.User;
import com.jfs57.auth_service.repository.UserRepository;
import com.jfs57.auth_service.security.JwtService;
import com.jfs57.auth_service.dto.CreateAdminRequest;
import com.jfs57.auth_service.dto.CreateAdminResponse;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Locale;
import com.jfs57.auth_service.dto.UserSummaryResponse;
import com.jfs57.auth_service.dto.UserPageResponse;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private String normalizeEmail(String email) {
    return email.trim().toLowerCase(Locale.ROOT);
}
    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Transactional
    public RegisterResponse register(RegisterRequest request) {

        if (request.role() != Role.MENTOR &&
                request.role() != Role.MENTEE) {
            throw new InvalidRegistrationRoleException(
                    "Public registration is allowed only for MENTOR and MENTEE");
        }

        String email = normalizeEmail(request.email());


if (userRepository.existsByEmail(email)) {
    throw new DuplicateEmailException(
            "Email is already registered");
}

        User user = new User();
        user.setName(request.name());
        user.setEmail(email);
        user.setRole(request.role());

        user.setPassword(
                passwordEncoder.encode(request.password()));

        User savedUser = userRepository.save(user);

        return new RegisterResponse(
                savedUser.getUserId(),
                savedUser.getName(),
                savedUser.getEmail(),
                savedUser.getRole(),
                "Registration successful"
        );
    }

    @Transactional(readOnly = true)
    public LoginResponse login(LoginRequest request) {

        String email = normalizeEmail(request.email());

User user = userRepository.findByEmail(email)
        .orElseThrow(() -> new InvalidCredentialsException(
                "Invalid email or password"));

        boolean passwordMatches = passwordEncoder.matches(
                request.password(),
                user.getPassword()
        );

        if (!passwordMatches) {
            throw new InvalidCredentialsException(
                    "Invalid email or password");
        }

        String token = jwtService.generateToken(user);

        return new LoginResponse(
                user.getUserId(),
                user.getName(),
                user.getEmail(),
                user.getRole(),
                token,
                "Bearer"
        );
    }
    @Transactional
public CreateAdminResponse createAdmin(CreateAdminRequest request) {

    String email = normalizeEmail(request.email());

if (userRepository.existsByEmail(email)) {
    throw new DuplicateEmailException(
            "Email is already registered");
}

    User admin = new User();
    admin.setName(request.name());
admin.setEmail(email);
    admin.setRole(Role.ADMIN);

    admin.setPassword(
            passwordEncoder.encode(request.password()));

    User savedAdmin = userRepository.save(admin);

    return new CreateAdminResponse(
            savedAdmin.getUserId(),
            savedAdmin.getName(),
            savedAdmin.getEmail(),
            savedAdmin.getRole(),
            "ADMIN created successfully"
    );
}
@Transactional(readOnly = true)
public UserPageResponse getAllUsers(
        int page,
        int size,
        String sortBy,
        String direction) {

    // Validate page number
    if (page < 0) {
        throw new IllegalArgumentException(
                "Page number cannot be negative");
    }

    // Validate page size
    if (size < 1 || size > 100) {
        throw new IllegalArgumentException(
                "Page size must be between 1 and 100");
    }

    // Allow only approved sorting fields
    if (!java.util.Set.of(
            "userId", "name", "email", "role", "createdAt"
    ).contains(sortBy)) {
        throw new IllegalArgumentException(
                "Invalid sorting field");
    }

    // Determine sorting direction
    Sort.Direction sortDirection;

    try {
        sortDirection = Sort.Direction.fromString(direction);
    } catch (IllegalArgumentException ex) {
        throw new IllegalArgumentException(
                "Direction must be asc or desc");
    }

    // Create pagination request
    Pageable pageable = PageRequest.of(
            page,
            size,
            Sort.by(sortDirection, sortBy)
    );

    // Fetch users from database
    Page<User> userPage = userRepository.findAll(pageable);

    // Convert entities into safe DTOs
    Page<UserSummaryResponse> responsePage =
            userPage.map(user -> new UserSummaryResponse(
                    user.getUserId(),
                    user.getName(),
                    user.getEmail(),
                    user.getRole(),
                    user.getCreatedAt()
            ));

    // Return pagination response
    return new UserPageResponse(
            responsePage.getContent(),
            responsePage.getNumber(),
            responsePage.getSize(),
            responsePage.getTotalElements(),
            responsePage.getTotalPages(),
            responsePage.isLast()
    );
}
}
