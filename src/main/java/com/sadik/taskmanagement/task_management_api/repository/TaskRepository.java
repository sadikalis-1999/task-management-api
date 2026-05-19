package com.sadik.taskmanagement.task_management_api.repository;

import com.sadik.taskmanagement.task_management_api.entity.Priority;
import com.sadik.taskmanagement.task_management_api.entity.Task;
import com.sadik.taskmanagement.task_management_api.entity.TaskStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TaskRepository extends JpaRepository<Task, UUID> {

    Page<Task> findByStatus(TaskStatus status, Pageable pageable);

    Page<Task> findByPriority(Priority priority, Pageable pageable);

    Page<Task> findByStatusAndPriority(TaskStatus status, Priority priority, Pageable pageable);
}