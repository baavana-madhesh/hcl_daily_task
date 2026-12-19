package com.hcl.assignment7.security;

import java.util.Date;
import java.util.List;
import javax.crypto.SecretKey;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import java.util.Base64;

@Service
public class JwtService {
    private final SecretKey key;
    private final long accessTokenMillis;

    public JwtService(@Value("${app.jwt.secret}") String secret,
                      @Value("${app.jwt.access-token-minutes}") long minutes) {
        this.key = Keys.hmacShaKeyFor(Base64.getDecoder().decode(secret));
        this.accessTokenMillis = minutes * 60_000L;
    }

    public String generateAccessToken(UserDetails user) {
        List<String> roles = user.getAuthorities().stream()
            .map(GrantedAuthority::getAuthority).toList();
        Date now = new Date();
        return Jwts.builder()
            .subject(user.getUsername())
            .claim("roles", roles)
            .issuedAt(now)
            .expiration(new Date(now.getTime() + accessTokenMillis))
            .signWith(key)
            .compact();
    }

    public String extractUsername(String token) {
        return Jwts.parser().verifyWith(key).build()
            .parseSignedClaims(token).getPayload().getSubject();
    }

    public boolean isValid(String token, UserDetails user) {
        String username = extractUsername(token);
        return username.equals(user.getUsername());
        // parseSignedClaims verifies signature and expiration; expired/invalid tokens throw.
    }
}
