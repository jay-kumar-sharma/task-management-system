package com.assignment.service;

import com.assignment.dto.AuthResponse;
import com.assignment.dto.LoginRequest;
import com.assignment.dto.RegisterRequest;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);
}