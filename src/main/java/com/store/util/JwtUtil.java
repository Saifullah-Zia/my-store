package com.store.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import com.store.entity.User;
import com.store.entity.UserRole;
import java.security.Key;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

public class JwtUtil {

    // Use final for constants and proper naming convention
    private static final Key KEY = Keys.secretKeyFor(SignatureAlgorithm.HS256);
    private static final long EXPIRATION_TIME = 1000 * 60 * 60; // 1 hour

    /**
     * Generate JWT token for User
     */
    public static String generateToken(User user) {
        // Convert roles to list of strings
        List<String> roles = user.getRoles().stream()
                .map(Enum::name)
                .collect(Collectors.toList());


        return Jwts.builder()
                .setSubject(user.getUsername())
                .claim("roles", roles)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(KEY)
                .compact();
    }

    // Extract username from Token - FIXED: made static and corrected method call
    public static String extractUsername(String token) {
        return parseToken(token).getBody().getSubject(); // FIXED: added parentheses
    }

    // Extract Role from token - FIXED: variable name and method call
    public static List<UserRole> extractRoles(String token) {
        @SuppressWarnings("unchecked")
        List<String> roles = parseToken(token).getBody().get("roles", List.class); // FIXED: variable name and method call

        return roles.stream()
                .map(UserRole::valueOf)
                .collect(Collectors.toList());
    }

    /**
     * Validate token
     */
    public static boolean validateToken(String token) {
        try {
            parseToken(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    // ✅ NEW: Extract expiration date
    public static Date extractExpiration(String token) {
        return parseToken(token).getBody().getExpiration();
    }

    // ✅ NEW: Check if token is expired
    public static boolean isTokenExpired(String token) {
        try {
            return extractExpiration(token).before(new Date());
        } catch (Exception e) {
            return true;
        }
    }


    /**
     * Parse and validate JWT token
     */
    private static io.jsonwebtoken.Jws<Claims> parseToken(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(KEY)
                .build()
                .parseClaimsJws(token);
    }
}