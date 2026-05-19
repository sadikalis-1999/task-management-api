package com.sadik.taskmanagement.task_management_api.service.impl;

import com.sadik.taskmanagement.task_management_api.dto.AuthRequest;
import com.sadik.taskmanagement.task_management_api.dto.AuthResponse;
import com.sadik.taskmanagement.task_management_api.entity.AppUser;
import com.sadik.taskmanagement.task_management_api.exception.DuplicateResourceException;
import com.sadik.taskmanagement.task_management_api.exception.UnauthorizedException;
import com.sadik.taskmanagement.task_management_api.repository.UserRepository;
import com.sadik.taskmanagement.task_management_api.security.JwtService;
import com.sadik.taskmanagement.task_management_api.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Override
    public AuthResponse register(AuthRequest request) {

        if (userRepository.existsByUsername(request.getUsername())) {
            throw new DuplicateResourceException("Username already exists");
        }

        AppUser user = AppUser.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .createdAt(LocalDateTime.now())
                .build();

        userRepository.save(user);

        String token = jwtService.generateToken(user.getUsername());

        return new AuthResponse(token);
    }

    @Override
    public AuthResponse login(AuthRequest request) {

        AppUser user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new UnauthorizedException("Invalid credentials"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new UnauthorizedException("Invalid credentials");
        }

        String token = jwtService.generateToken(user.getUsername());

        return new AuthResponse(token);
    }
}