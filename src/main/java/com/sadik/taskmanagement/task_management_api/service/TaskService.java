package com.sadik.taskmanagement.task_management_api.service;

import com.sadik.taskmanagement.task_management_api.dto.TaskRequest;
import com.sadik.taskmanagement.task_management_api.dto.TaskResponse;
import com.sadik.taskmanagement.task_management_api.entity.Priority;
import com.sadik.taskmanagement.task_management_api.entity.TaskStatus;
import org.springframework.data.domain.Page;

import java.util.UUID;

public interface TaskService {

    TaskResponse createTask(TaskRequest request);

    Page<TaskResponse> getAllTasks(
            int page,
            int size,
            String sortBy,
            String sortDirection,
            TaskStatus status,
            Priority priority
    );

    TaskResponse getTaskById(UUID id);

    TaskResponse updateTask(UUID id, TaskRequest request);

    void deleteTask(UUID id);
}