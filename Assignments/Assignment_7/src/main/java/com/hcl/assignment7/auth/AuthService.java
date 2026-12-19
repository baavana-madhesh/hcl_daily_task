package com.hcl.assignment7.auth;

import com.hcl.assignment7.security.JwtService;
import com.hcl.assignment7.user.*;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.time.Instant;
import java.util.Base64;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.*;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {
    private final AuthenticationManager authenticationManager;
    private final AppUserRepository users;
    private final PasswordEncoder encoder;
    private final JwtService jwtService;
    private final UserDetailsService userDetailsService;
    private final RefreshTokenRepository refreshTokens;
    private final long refreshDays;
    private final SecureRandom random = new SecureRandom();

    public AuthService(AuthenticationManager authenticationManager, AppUserRepository users,
                       PasswordEncoder encoder, JwtService jwtService,
                       UserDetailsService userDetailsService, RefreshTokenRepository refreshTokens,
                       @Value("${app.jwt.refresh-token-days}") long refreshDays) {
        this.authenticationManager = authenticationManager; this.users = users; this.encoder = encoder;
        this.jwtService = jwtService; this.userDetailsService = userDetailsService;
        this.refreshTokens = refreshTokens; this.refreshDays = refreshDays;
    }

    @Transactional
    public void registerStudent(String username, String password) {
        if (users.existsByUsername(username)) throw new IllegalArgumentException("Username already exists");
        users.save(new AppUser(username, encoder.encode(password), Role.STUDENT));
    }

    @Transactional
    public AuthDtos.TokenResponse login(String username, String password) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(username, password));
        return issueTokens(userDetailsService.loadUserByUsername(username));
    }

    @Transactional
    public AuthDtos.TokenResponse refresh(String rawToken) {
        String hash = sha256(rawToken);
        RefreshToken stored = refreshTokens.findByTokenHash(hash)
            .orElseThrow(() -> new BadCredentialsException("Invalid refresh token"));
        if (stored.isRevoked() || stored.getExpiresAt().isBefore(Instant.now())) {
            throw new BadCredentialsException("Refresh token expired or revoked");
        }
        stored.revoke(); // rotation: one-time use; old token cannot be replayed
        return issueTokens(userDetailsService.loadUserByUsername(stored.getUsername()));
    }

    @Transactional
    public void logout(String rawToken) {
        refreshTokens.findByTokenHash(sha256(rawToken)).ifPresent(RefreshToken::revoke);
    }

    private AuthDtos.TokenResponse issueTokens(UserDetails user) {
        String access = jwtService.generateAccessToken(user);
        byte[] bytes = new byte[32]; random.nextBytes(bytes);
        String refresh = Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
        refreshTokens.save(new RefreshToken(sha256(refresh), user.getUsername(),
            Instant.now().plusSeconds(refreshDays * 86400)));
        return new AuthDtos.TokenResponse(access, refresh, "Bearer", 300);
    }

    private String sha256(String value) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA-256").digest(value.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(digest);
        } catch (Exception ex) { throw new IllegalStateException(ex); }
    }
}
