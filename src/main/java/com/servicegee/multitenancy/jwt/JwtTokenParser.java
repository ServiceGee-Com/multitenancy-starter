package com.servicegee.multitenancy.jwt;

import java.security.Key;
import java.util.Optional;

import org.springframework.util.StringUtils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

public class JwtTokenParser {

    private final JwtSecurityProperties jwtSecurityProperties;

    public JwtTokenParser(JwtSecurityProperties jwtSecurityProperties) {
        this.jwtSecurityProperties = jwtSecurityProperties;
    }

    public boolean validate(String token) {
        try {
            parseClaims(token);
            return true;
        } catch (JwtException | IllegalArgumentException ex) {
            return false;
        }
    }

    public Claims parseClaims(String token) {
        if (!StringUtils.hasText(token)) {
            throw new IllegalArgumentException("JWT token must not be blank");
        }

        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public String extractStringClaim(String token, String claimName) {
        Claims claims = parseClaims(token);
        Object value = claims.get(claimName);
        return value != null ? value.toString() : null;
    }

    public Integer extractIntegerClaim(String token, String claimName) {
        Claims claims = parseClaims(token);
        Object value = claims.get(claimName);
        if (value == null) {
            return null;
        }

        if (value instanceof Integer integerValue) {
            return integerValue;
        }

        if (value instanceof Long longValue) {
            return longValue.intValue();
        }

        try {
            return Integer.valueOf(value.toString());
        } catch (NumberFormatException ex) {
            return null;
        }
    }

    public String extractSubject(String token) {
        return parseClaims(token).getSubject();
    }

    public Optional<Claims> tryParseClaims(String token) {
        try {
            return Optional.of(parseClaims(token));
        } catch (Exception ex) {
            return Optional.empty();
        }
    }

    private Key getSigningKey() {
        String secret = jwtSecurityProperties.getSecret();
        if (!StringUtils.hasText(secret)) {
            throw new IllegalStateException("security.jwt.secret is not configured");
        }

        byte[] keyBytes = Decoders.BASE64.decode(secret);
        return Keys.hmacShaKeyFor(keyBytes);
    }
}