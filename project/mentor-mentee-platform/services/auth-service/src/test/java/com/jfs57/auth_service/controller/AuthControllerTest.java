
package com.jfs57.auth_service.controller;

import com.jfs57.auth_service.config.SecurityConfig;
import com.jfs57.auth_service.dto.*;
import com.jfs57.auth_service.entity.Role;
import com.jfs57.auth_service.security.JwtService;
import com.jfs57.auth_service.service.AuthService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.security.test.context.support.WithMockUser;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AuthController.class)
@Import(SecurityConfig.class)
class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private AuthService authService;

    @MockitoBean
    private JwtService jwtService;


    // 1. Successful registration

    @Test
    void shouldRegisterMenteeSuccessfully() throws Exception {

        RegisterResponse response = new RegisterResponse(
                1L,
                "Arun",
                "arun@example.com",
                Role.MENTEE,
                "Registration successful"
        );

        when(authService.register(any(RegisterRequest.class)))
                .thenReturn(response);

        mockMvc.perform(post("/api/auth/register")
                        .contentType(APPLICATION_JSON)
                        .content("""
                                {
                                    "name": "Arun",
                                    "email": "arun@example.com",
                                    "password": "Password123",
                                    "role": "MENTEE"
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Arun"))
                .andExpect(jsonPath("$.email").value("arun@example.com"))
                .andExpect(jsonPath("$.role").value("MENTEE"));
    }


    // 2. Registration validation failure

    @Test
    void shouldRejectRegistrationWithInvalidData() throws Exception {

        mockMvc.perform(post("/api/auth/register")
                        .contentType(APPLICATION_JSON)
                        .content("""
                                {
                                    "name": "",
                                    "email": "invalid-email",
                                    "password": "123",
                                    "role": "MENTEE"
                                }
                                """))
                .andExpect(status().isBadRequest());
    }


    // 3. Successful login

    @Test
    void shouldLoginSuccessfully() throws Exception {

        LoginResponse response = new LoginResponse(
                1L,
                "Arun",
                "arun@example.com",
                Role.MENTEE,
                "mock-jwt-token",
                "Bearer"
        );

        when(authService.login(any(LoginRequest.class)))
                .thenReturn(response);

        mockMvc.perform(post("/api/auth/login")
                        .contentType(APPLICATION_JSON)
                        .content("""
                                {
                                    "email": "arun@example.com",
                                    "password": "Password123"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("arun@example.com"))
                .andExpect(jsonPath("$.accessToken").value("mock-jwt-token"))
                .andExpect(jsonPath("$.tokenType").value("Bearer"));
    }


    // 4. Get authenticated user's details

    @Test
    @WithMockUser(username = "1", roles = "MENTEE")
    void shouldGetCurrentUserSuccessfully() throws Exception {

        mockMvc.perform(get("/api/auth/me"))
                .andExpect(status().isOk());
    }


    // 5. ADMIN can access admin-test

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldAllowAdminToAccessAdminTest() throws Exception {

        mockMvc.perform(get("/api/auth/admin-test"))
                .andExpect(status().isOk())
                .andExpect(content().string(
                        "Welcome ADMIN! Access granted."
                ));
    }


    // 6. MENTEE cannot access admin-test

    @Test
    @WithMockUser(roles = "MENTEE")
    void shouldDenyMenteeAccessToAdminTest() throws Exception {

        mockMvc.perform(get("/api/auth/admin-test"))
                .andExpect(status().isForbidden());
    }


    // 7. ADMIN can create another ADMIN

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldAllowAdminToCreateAdmin() throws Exception {

        CreateAdminResponse response = new CreateAdminResponse(
                2L,
                "New Admin",
                "admin2@example.com",
                Role.ADMIN,
                "Admin created successfully"
        );

        when(authService.createAdmin(any(CreateAdminRequest.class)))
                .thenReturn(response);

        mockMvc.perform(post("/api/auth/admins")
                        .contentType(APPLICATION_JSON)
                        .content("""
                                {
                                    "name": "New Admin",
                                    "email": "admin2@example.com",
                                    "password": "Password123"
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("New Admin"))
                .andExpect(jsonPath("$.role").value("ADMIN"));
    }


    // 8. MENTEE cannot create ADMIN

    @Test
    @WithMockUser(roles = "MENTEE")
    void shouldDenyMenteeAccessToCreateAdmin() throws Exception {

        mockMvc.perform(post("/api/auth/admins")
                        .contentType(APPLICATION_JSON)
                        .content("""
                                {
                                    "name": "New Admin",
                                    "email": "admin2@example.com",
                                    "password": "Password123"
                                }
                                """))
                .andExpect(status().isForbidden());
    }


    // 9. ADMIN can retrieve paginated users

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldAllowAdminToGetAllUsers() throws Exception {

        UserSummaryResponse user = new UserSummaryResponse(
                1L,
                "Arun",
                "arun@example.com",
                Role.MENTEE,
                null
        );

        UserPageResponse response = new UserPageResponse(
                List.of(user),
                0,
                2,
                1,
                1,
                true
        );

        when(authService.getAllUsers(0, 2, "name", "asc"))
                .thenReturn(response);

        mockMvc.perform(get("/api/auth/users")
                        .param("page", "0")
                        .param("size", "2")
                        .param("sortBy", "name")
                        .param("direction", "asc"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.users[0].name").value("Arun"))
                .andExpect(jsonPath("$.currentPage").value(0))
                .andExpect(jsonPath("$.totalElements").value(1));
    }


    // 10. MENTEE cannot retrieve all users

    @Test
    @WithMockUser(roles = "MENTEE")
    void shouldDenyMenteeAccessToGetAllUsers() throws Exception {

        mockMvc.perform(get("/api/auth/users"))
                .andExpect(status().isForbidden());
    }


    // 11. Unauthenticated users cannot retrieve all users

    @Test
    void shouldRejectUnauthenticatedAccessToGetAllUsers() throws Exception {

        mockMvc.perform(get("/api/auth/users"))
                .andExpect(status().isUnauthorized());
    }
}
