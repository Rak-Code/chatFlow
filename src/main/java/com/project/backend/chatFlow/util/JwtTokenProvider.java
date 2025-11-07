package com.project.backend.chatFlow.util;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Component
public class JwtTokenProvider {

    private final SecretKey key;
    private final long validityInMillis;

    public JwtTokenProvider(@Value("${jwt.secret}") String secret,
                            @Value("${jwt.expiration-ms}") long validityInMillis) {
        this.key = Keys.hmacShaKeyFor(secret.getBytes());
        this.validityInMillis = validityInMillis;
    }

    public String createToken(String username, String role) {
        // ✅ Use a Map instead of immutable Claims
        Map<String, Object> claims = new HashMap<>();
        claims.put("sub", username);
        if (role != null) {
            claims.put("role", role); // e.g. "ROLE_USER"
        }

        Date now = new Date();
        Date expiry = new Date(now.getTime() + validityInMillis);

        // ✅ JJWT 0.12 syntax: use builder().claims(Map)
        return Jwts.builder()
                .claims(claims)
                .issuedAt(now)
                .expiration(expiry)
                .signWith(key)
                .compact();
    }

    public boolean validateToken(String token) {
        try {
            // ✅ JJWT 0.12 parsing syntax
            Jws<Claims> parsed = Jwts.parser()
                    .verifyWith(key)
                    .build()
                    .parseSignedClaims(token);

            return !parsed.getPayload().getExpiration().before(new Date());
        } catch (JwtException | IllegalArgumentException ex) {
            return false;
        }
    }

    public String getUsername(String token) {
        Jws<Claims> parsed = Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token);

        // ✅ "sub" is the subject claim
        return parsed.getPayload().getSubject();
    }

    // ✅ Extract role from JWT claims
    public String getRole(String token) {
        Jws<Claims> parsed = Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token);

        Object role = parsed.getPayload().get("role");
        return role != null ? role.toString() : null;
    }
}
