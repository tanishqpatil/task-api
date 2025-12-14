package com.task.auth.service;

import com.task.auth.dto.request.LoginRequest;
import com.task.auth.dto.request.RegisterRequest;
import com.task.auth.dto.response.AuthResponse;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);
}
