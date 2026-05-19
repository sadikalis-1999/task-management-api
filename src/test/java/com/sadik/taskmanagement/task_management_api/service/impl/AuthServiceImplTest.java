package com.sadik.taskmanagement.task_management_api.service.impl;

import com.sadik.taskmanagement.task_management_api.dto.AuthRequest;
import com.sadik.taskmanagement.task_management_api.dto.AuthResponse;
import com.sadik.taskmanagement.task_management_api.entity.AppUser;
import com.sadik.taskmanagement.task_management_api.exception.DuplicateResourceException;
import com.sadik.taskmanagement.task_management_api.exception.UnauthorizedException;
import com.sadik.taskmanagement.task_management_api.repository.UserRepository;
import com.sadik.taskmanagement.task_management_api.security.JwtService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtService jwtService;

    @InjectMocks
    private AuthServiceImpl authService;

    @Test
    void register_shouldReturnToken_whenValidRequest() {
        AuthRequest request = new AuthRequest();
        request.setUsername("sadik");
        request.setPassword("Password123");

        when(userRepository.existsByUsername("sadik")).thenReturn(false);
        when(passwordEncoder.encode("Password123")).thenReturn("encodedPassword");
        when(jwtService.generateToken("sadik")).thenReturn("mock-jwt-token");

        AuthResponse response = authService.register(request);

        assertNotNull(response);
        assertEquals("mock-jwt-token", response.getToken());

        verify(userRepository, times(1)).save(any(AppUser.class));
    }

    @Test
    void register_shouldThrowException_whenUsernameAlreadyExists() {
        AuthRequest request = new AuthRequest();
        request.setUsername("sadik");

        when(userRepository.existsByUsername("sadik")).thenReturn(true);

        assertThrows(
                DuplicateResourceException.class,
                () -> authService.register(request)
        );

        verify(userRepository, never()).save(any());
    }

    @Test
    void login_shouldReturnToken_whenCredentialsValid() {
        AuthRequest request = new AuthRequest();
        request.setUsername("sadik");
        request.setPassword("Password123");

        AppUser user = AppUser.builder()
                .username("sadik")
                .password("encodedPassword")
                .build();

        when(userRepository.findByUsername("sadik"))
                .thenReturn(Optional.of(user));

        when(passwordEncoder.matches("Password123", "encodedPassword"))
                .thenReturn(true);

        when(jwtService.generateToken("sadik"))
                .thenReturn("mock-jwt-token");

        AuthResponse response = authService.login(request);

        assertNotNull(response);
        assertEquals("mock-jwt-token", response.getToken());
    }

    @Test
    void login_shouldThrowException_whenPasswordInvalid() {
        AuthRequest request = new AuthRequest();
        request.setUsername("sadik");
        request.setPassword("WrongPassword");

        AppUser user = AppUser.builder()
                .username("sadik")
                .password("encodedPassword")
                .build();

        when(userRepository.findByUsername("sadik"))
                .thenReturn(Optional.of(user));

        when(passwordEncoder.matches("WrongPassword", "encodedPassword"))
                .thenReturn(false);

        assertThrows(
                UnauthorizedException.class,
                () -> authService.login(request)
        );
    }
}
