package com.sadik.taskmanagement.task_management_api.service.impl;

import com.sadik.taskmanagement.task_management_api.dto.TaskRequest;
import com.sadik.taskmanagement.task_management_api.dto.TaskResponse;
import com.sadik.taskmanagement.task_management_api.entity.Priority;
import com.sadik.taskmanagement.task_management_api.entity.Task;
import com.sadik.taskmanagement.task_management_api.entity.TaskStatus;
import com.sadik.taskmanagement.task_management_api.exception.ResourceNotFoundException;
import com.sadik.taskmanagement.task_management_api.repository.TaskRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceImplTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskServiceImpl taskService;

    private Task buildTask() {
        return Task.builder()
                .id(UUID.randomUUID())
                .title("Sample Task")
                .description("Sample Description")
                .status(TaskStatus.PENDING)
                .priority(Priority.HIGH)
                .dueDate(LocalDateTime.now().plusDays(2))
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
    }

    private TaskRequest buildRequest() {
        TaskRequest request = new TaskRequest();
        request.setTitle("Sample Task");
        request.setDescription("Sample Description");
        request.setStatus(TaskStatus.PENDING);
        request.setPriority(Priority.HIGH);
        request.setDueDate(LocalDateTime.now().plusDays(2));
        return request;
    }

    @Test
    void createTask_shouldReturnCreatedTask() {
        Task task = buildTask();

        when(taskRepository.save(any(Task.class))).thenReturn(task);

        TaskResponse response = taskService.createTask(buildRequest());

        assertNotNull(response);
        assertEquals("Sample Task", response.getTitle());

        verify(taskRepository, times(1)).save(any(Task.class));
    }

    @Test
    void getTaskById_shouldReturnTask_whenTaskExists() {
        Task task = buildTask();

        when(taskRepository.findById(task.getId()))
                .thenReturn(Optional.of(task));

        TaskResponse response = taskService.getTaskById(task.getId());

        assertNotNull(response);
        assertEquals(task.getId(), response.getId());
    }

    @Test
    void getTaskById_shouldThrowException_whenTaskNotFound() {
        UUID id = UUID.randomUUID();

        when(taskRepository.findById(id))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> taskService.getTaskById(id)
        );
    }

    @Test
    void updateTask_shouldReturnUpdatedTask() {
        Task task = buildTask();
        TaskRequest request = buildRequest();
        request.setTitle("Updated Task");

        when(taskRepository.findById(task.getId()))
                .thenReturn(Optional.of(task));

        when(taskRepository.save(any(Task.class)))
                .thenReturn(task);

        TaskResponse response = taskService.updateTask(task.getId(), request);

        assertNotNull(response);
        verify(taskRepository).save(task);
    }

    @Test
    void deleteTask_shouldDeleteTask_whenExists() {
        Task task = buildTask();

        when(taskRepository.findById(task.getId()))
                .thenReturn(Optional.of(task));

        taskService.deleteTask(task.getId());

        verify(taskRepository, times(1)).delete(task);
    }

    @Test
    void getAllTasks_shouldReturnPagedTasks() {
        Task task = buildTask();

        Page<Task> taskPage = new PageImpl<>(List.of(task));

        when(taskRepository.findAll(any(Pageable.class)))
                .thenReturn(taskPage);

        Page<TaskResponse> response = taskService.getAllTasks(
                0,
                10,
                "createdAt",
                "desc",
                null,
                null
        );

        assertNotNull(response);
        assertEquals(1, response.getTotalElements());
    }
}
