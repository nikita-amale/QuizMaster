package com.nikita.quizweb.service;

import com.nikita.quizweb.dto.AuthResponse;
import com.nikita.quizweb.dto.LoginRequest;
import com.nikita.quizweb.dto.RegisterRequest;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);

    Object me(String email);
}