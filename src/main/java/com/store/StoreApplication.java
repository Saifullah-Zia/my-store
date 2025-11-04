package com.store;

import com.store.entity.UserRole;
import com.store.service.AuthService;
import com.store.util.JwtUtil;
import com.store.util.RoleValidator;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class StoreApplication {

    private static final AuthService authService = new AuthService();

    public static void main(String[] args) {
        SpringApplication.run(StoreApplication.class, args);
        runDemo();
    }

    private static void runDemo() {
        System.out.println("=== JWT Authentication Demo ===\n");

        testAuthentication("admin", "admin123");
        testAuthentication("user", "user123");
        testAuthentication("editor", "editor123");
        testAuthentication("admin_editor", "admineditor123");
        testAuthentication("admin", "wrongpassword");
    }

    private static void testAuthentication(String username, String password) {
        System.out.println("Attempting to authenticate: " + username);

        String token = authService.authenticate(username, password);

        if (token != null) {
            System.out.println("✅ Authentication SUCCESSFUL!");
            System.out.println("Generated JWT Token: " + token.substring(0, 50) + "...");
            System.out.println("Username from token: " + JwtUtil.extractUsername(token));
            System.out.println("Roles from token: " + JwtUtil.extractRoles(token));

            testAuthorization(token);

            System.out.println("Token is valid: " + JwtUtil.validateToken(token));
            System.out.println("Token is expired: " + JwtUtil.isTokenExpired(token));
        } else {
            System.out.println("❌ Authentication FAILED for: " + username);
        }
        System.out.println("---".repeat(20));
    }

    private static void testAuthorization(String token) {
        System.out.println("\n🔒 Testing Authorization:");

        boolean isAdmin = RoleValidator.hasRole(token, UserRole.ADMIN);
        System.out.println("Has ADMIN role: " + isAdmin);

        boolean isUser = RoleValidator.hasRole(token, UserRole.USER);
        System.out.println("Has USER role: " + isUser);

        boolean isEditor = RoleValidator.hasRole(token, UserRole.EDITOR);
        System.out.println("Has EDITOR role: " + isEditor);

        boolean hasAnyRole = RoleValidator.hasAnyRole(token,
                java.util.Arrays.asList(UserRole.ADMIN, UserRole.EDITOR));
        System.out.println("Has ADMIN or EDITOR role: " + hasAnyRole);
    }
}
