
package com.jfs57.auth_service.security;

import com.jfs57.auth_service.config.SecurityConfig;
import com.jfs57.auth_service.controller.AuthController;
import com.jfs57.auth_service.entity.Role;
import com.jfs57.auth_service.entity.User;
import com.jfs57.auth_service.service.AuthService;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.test.web.servlet.MockMvc;

import javax.crypto.SecretKey;
import java.util.Date;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(
        controllers = AuthController.class,
        properties = {
                "security.jwt.secret=MDEyMzQ1Njc4OWFiY2RlZjAxMjM0NTY3ODlhYmNkZWY=",
                "security.jwt.expiration-ms=900000"
        }
)
@Import({SecurityConfig.class, JwtService.class})
class JwtSecurityIntegrationTest {

    private static final String TEST_SECRET =
            "MDEyMzQ1Njc4OWFiY2RlZjAxMjM0NTY3ODlhYmNkZWY=";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JwtService jwtService;

    @MockitoBean
    private AuthService authService;


    // Helper: Generate a real JWT using JwtService

    private String generateToken(Role role) {

        User user = new User();

        ReflectionTestUtils.setField(user, "userId", 1L);

        user.setEmail("test@example.com");
        user.setRole(role);

        return jwtService.generateToken(user);
    }


    // Helper: Generate an expired JWT

    private String generateExpiredToken(Role role) {

        byte[] keyBytes = Decoders.BASE64.decode(TEST_SECRET);

        SecretKey key = Keys.hmacShaKeyFor(keyBytes);

        Date now = new Date();

        return Jwts.builder()
                .subject("1")
                .claim("email", "test@example.com")
                .claim("role", role.name())
                .issuedAt(new Date(now.getTime() - 10000))
                .expiration(new Date(now.getTime() - 5000))
                .signWith(key)
                .compact();
    }


    // 1. Valid MENTEE JWT

    @Test
    void shouldAllowAccessWithValidMenteeToken() throws Exception {

        String token = generateToken(Role.MENTEE);

        mockMvc.perform(get("/api/auth/me")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk());
    }


    // 2. Invalid JWT

    @Test
    void shouldRejectInvalidToken() throws Exception {

        mockMvc.perform(get("/api/auth/me")
                        .header("Authorization", "Bearer invalid-token"))
                .andExpect(status().isUnauthorized());
    }


    // 3. Expired JWT

    @Test
    void shouldRejectExpiredToken() throws Exception {

        String token = generateExpiredToken(Role.MENTEE);

        mockMvc.perform(get("/api/auth/me")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isUnauthorized());
    }


    // 4. MENTEE cannot access ADMIN endpoint

    @Test
    void shouldDenyMenteeAccessToAdminEndpoint() throws Exception {

        String token = generateToken(Role.MENTEE);

        mockMvc.perform(get("/api/auth/admin-test")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isForbidden());
    }


    // 5. ADMIN can access ADMIN endpoint

    @Test
    void shouldAllowAdminAccessToAdminEndpoint() throws Exception {

        String token = generateToken(Role.ADMIN);

        mockMvc.perform(get("/api/auth/admin-test")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk());
    }


    // 6. Missing JWT

    @Test
    void shouldRejectRequestWithoutToken() throws Exception {

        mockMvc.perform(get("/api/auth/me"))
                .andExpect(status().isUnauthorized());
    }
}
