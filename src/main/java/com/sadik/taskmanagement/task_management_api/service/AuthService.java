package com.sadik.taskmanagement.task_management_api.service;

import com.sadik.taskmanagement.task_management_api.dto.AuthRequest;
import com.sadik.taskmanagement.task_management_api.dto.AuthResponse;

public interface AuthService {

    AuthResponse register(AuthRequest request);

    AuthResponse login(AuthRequest request);
}