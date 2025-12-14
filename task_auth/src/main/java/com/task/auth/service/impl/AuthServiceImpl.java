package com.task.auth.service.impl;

import com.task.auth.dto.request.LoginRequest;
import com.task.auth.dto.request.RegisterRequest;
import com.task.auth.dto.response.AuthResponse;
import com.task.auth.entity.RefreshToken;
import com.task.auth.entity.Role;
import com.task.auth.entity.User;
import com.task.auth.exception.InvalidCredentialsException;
import com.task.auth.exception.UserAlreadyExistsException;
import com.task.auth.exception.UserNotFoundException;
import com.task.auth.repository.RoleRepository;
import com.task.auth.repository.UserRepository;
import com.task.auth.security.JwtTokenProvider;
import com.task.auth.service.AuthService;
import com.task.auth.service.RefreshTokenService;
import com.task.auth.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;

@Service
@RequiredArgsConstructor
@Transactional
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;
    private final RefreshTokenService refreshTokenService;

    @Override
    public AuthResponse register(RegisterRequest request) {
        // Check if username exists
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new UserAlreadyExistsException("Username already exists");
        }

        // Check if email exists
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new UserAlreadyExistsException("Email already exists");
        }

        // Create new user
        User user = User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .isEnabled(true)
                .isLocked(false)
                .build();

        // Assign default role (ROLE_USER)
        Role userRole = roleRepository.findByName("ROLE_USER")
                .orElseThrow(() -> new UserNotFoundException("Role not found"));

        Set<Role> roles = new HashSet<>();
        roles.add(userRole);
        user.setRoles(roles);

        // Save user
        User savedUser = userRepository.save(user);

        // Generate tokens
        String accessToken = jwtTokenProvider.generateToken(savedUser.getUsername());
        RefreshToken refreshToken = refreshTokenService.createRefreshToken(savedUser);

        return AuthResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken.getToken())
                .user(userService.convertToResponse(savedUser))
                .build();
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        // Find user by username or email
        User user = userRepository.findByUsername(request.getUsernameOrEmail())
                .orElseGet(() -> userRepository.findByEmail(request.getUsernameOrEmail())
                        .orElseThrow(() -> new InvalidCredentialsException("Invalid username/email or password")));

        // Check if account is locked
        if (user.getIsLocked()) {
            throw new InvalidCredentialsException("Account is locked");
        }

        // Check if account is enabled
        if (!user.getIsEnabled()) {
            throw new InvalidCredentialsException("Account is disabled");
        }

        // Validate password
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new InvalidCredentialsException("Invalid username/email or password");
        }

        // Generate tokens
        String accessToken = jwtTokenProvider.generateToken(user.getUsername());
        RefreshToken refreshToken = refreshTokenService.createRefreshToken(user);

        return AuthResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken.getToken())
                .user(userService.convertToResponse(user))
                .build();
    }
}
