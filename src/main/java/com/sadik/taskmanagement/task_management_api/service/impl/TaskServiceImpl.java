package com.sadik.taskmanagement.task_management_api.service.impl;

import com.sadik.taskmanagement.task_management_api.dto.TaskRequest;
import com.sadik.taskmanagement.task_management_api.dto.TaskResponse;
import com.sadik.taskmanagement.task_management_api.entity.Priority;
import com.sadik.taskmanagement.task_management_api.entity.Task;
import com.sadik.taskmanagement.task_management_api.entity.TaskStatus;
import com.sadik.taskmanagement.task_management_api.exception.ResourceNotFoundException;
import com.sadik.taskmanagement.task_management_api.mapper.TaskMapper;
import com.sadik.taskmanagement.task_management_api.repository.TaskRepository;
import com.sadik.taskmanagement.task_management_api.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;

    @Override
    public TaskResponse createTask(TaskRequest request) {
        Task task = TaskMapper.toEntity(request);
        return TaskMapper.toResponse(taskRepository.save(task));
    }

    @Override
    public Page<TaskResponse> getAllTasks(
            int page,
            int size,
            String sortBy,
            String sortDirection,
            TaskStatus status,
            Priority priority
    ) {

        List<String> allowedSortFields = List.of(
                "createdAt",
                "updatedAt",
                "title",
                "dueDate",
                "priority",
                "status"
        );

        if (!allowedSortFields.contains(sortBy)) {
            throw new IllegalArgumentException("Invalid sort field");
        }

        Sort sort = sortDirection.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Task> tasks;

        if (status != null && priority != null) {
            tasks = taskRepository.findByStatusAndPriority(status, priority, pageable);
        } else if (status != null) {
            tasks = taskRepository.findByStatus(status, pageable);
        } else if (priority != null) {
            tasks = taskRepository.findByPriority(priority, pageable);
        } else {
            tasks = taskRepository.findAll(pageable);
        }

        return tasks.map(TaskMapper::toResponse);
    }

    @Override
    public TaskResponse getTaskById(UUID id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));

        return TaskMapper.toResponse(task);
    }

    @Override
    public TaskResponse updateTask(UUID id, TaskRequest request) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));

        TaskMapper.updateEntity(task, request);

        return TaskMapper.toResponse(taskRepository.save(task));
    }

    @Override
    public void deleteTask(UUID id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));

        taskRepository.delete(task);
    }
}