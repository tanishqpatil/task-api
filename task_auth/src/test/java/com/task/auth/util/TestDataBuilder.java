package com.task.auth.util;

import com.task.auth.dto.request.LoginRequest;
import com.task.auth.dto.request.RegisterRequest;
import com.task.auth.entity.Role;
import com.task.auth.entity.User;

import java.util.HashSet;
import java.util.Set;

public class TestDataBuilder {

    public static User createTestUser() {
        return User.builder()
                .id(1L)
                .username("testuser")
                .email("test@example.com")
                .password("$2a$10$encodedpassword")
                .firstName("Test")
                .lastName("User")
                .isEnabled(true)
                .isLocked(false)
                .roles(new HashSet<>(Set.of(createUserRole())))
                .build();
    }

    public static User createAdminUser() {
        return User.builder()
                .id(2L)
                .username("admin")
                .email("admin@example.com")
                .password("$2a$10$encodedpassword")
                .firstName("Admin")
                .lastName("User")
                .isEnabled(true)
                .isLocked(false)
                .roles(new HashSet<>(Set.of(createAdminRole())))
                .build();
    }

    public static Role createUserRole() {
        return Role.builder()
                .id(1L)
                .name("ROLE_USER")
                .description("Standard user role")
                .build();
    }

    public static Role createAdminRole() {
        return Role.builder()
                .id(2L)
                .name("ROLE_ADMIN")
                .description("Administrator role")
                .build();
    }

    public static RegisterRequest createRegisterRequest() {
        return RegisterRequest.builder()
                .username("newuser")
                .email("newuser@example.com")
                .password("password123")
                .firstName("New")
                .lastName("User")
                .build();
    }

    public static LoginRequest createLoginRequest() {
        return LoginRequest.builder()
                .usernameOrEmail("testuser")
                .password("password123")
                .build();
    }
}
