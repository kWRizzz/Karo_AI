package com.karoai.task.service;

import com.karoai.task.entity.*;
import com.karoai.task.dto.*;
import com.karoai.task.repository.TaskRepository;


import com.karoai.task.repository.CategoryRepository;

import com.karoai.user.repository.UserRepository;
import com.karoai.exception.ResourceNotFoundException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.*;

import java.time.LocalDateTime;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final com.karoai.task.repository.CategoryRepository categoryRepository;
    private final UserRepository userRepository;

    public TaskService(
        TaskRepository taskRepository,
        CategoryRepository categoryRepository,
        UserRepository userRepository
    ) {
        this.taskRepository = taskRepository;
        this.categoryRepository = categoryRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public TaskResponse create(Long userId, CreateTaskRequest request) {

        var user = userRepository.findById(userId)
            .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        validateDates(request.startAt(), request.deadLine());

        Task task = new Task();
        task.setUser(user);

        task.setTitle(request.title().trim());
        task.setDescription(request.description());
        task.setPriority(
            request.priority() == null
                ? TaskPriority.MEDIUM
                : request.priority()
        );

        task.setStartAt(request.startAt());
        task.setDeadline(request.deadLine());
        task.setEstimatedMinutes(request.estimatedMiutes());

        if (request.categoryId() != null) {
            task.setCategory(getCategory(userId, request.categoryId()));
        }

        return map(taskRepository.save(task));
    }

    @Transactional(readOnly = true)
    public Page<TaskResponse> getAll(
        Long userId,
        TaskStatus status,
        int page,
        int size
    ) {

        if (page < 0 || size < 1 || size > 100) {
            throw new IllegalArgumentException("Invalid pagination values");
        }

        Pageable pageable = PageRequest.of(
            page,
            size,
            Sort.by("createdAt").descending()
        );

        Page<Task> tasks = status == null
            ? taskRepository.findAllByUser_Id(userId, pageable)
            : taskRepository.findAllByUser_IdAndStatus(
                userId, status, pageable
            );

        return tasks.map(this::map);
    }

    @Transactional(readOnly = true)
    public TaskResponse getById(Long userId, Long taskId) {

        return map(findTask(userId, taskId));
    }

    @Transactional
    public TaskResponse update(
        Long userId,
        Long taskId,
        UpdateTaskRequest request
    ) {

        Task task = findTask(userId, taskId);

        validateDates(request.startAt(), request.deadline());

        task.setTitle(request.title().trim());
        task.setDescription(request.description());
        task.setPriority(request.priority() == null
            ? TaskPriority.MEDIUM : request.priority());

        task.setStartAt(request.startAt());
        task.setDeadline(request.deadline());
        task.setEstimatedMinutes(request.estimatedMinutes());

        if (request.actualMinutes() != null) {
            task.setActualMinutes(request.actualMinutes());
        }

        task.setCategory(
            request.categoryId() == null
                ? null
                : getCategory(userId, request.categoryId())
        );

        return map(task);
    }

    @Transactional
    public TaskResponse updateStatus(
        Long userId,
        Long taskId,
        TaskStatusRequest request
    ) {

        Task task = findTask(userId, taskId);

        task.setStatus(request.status());

        task.setCompletedAt(
            request.status() == TaskStatus.COMPLETED
                ? LocalDateTime.now()
                : null
        );

        return map(task);
    }

    @Transactional
    public void delete(Long userId, Long taskId) {
        Task task = findTask(userId, taskId);
        taskRepository.delete(task);
    }

    private Task findTask(Long userId, Long taskId) {
        return taskRepository.findByIdAndUser_Id(taskId, userId)
            .orElseThrow(() ->
                new ResourceNotFoundException("Task not found")
            );
    }

    private Category getCategory(Long userId, Long categoryId) {
        return categoryRepository.findByIdAndUser_Id(categoryId, userId)
            .orElseThrow(() ->
                new ResourceNotFoundException("Category not found")
            );
    }

    private void validateDates(
        LocalDateTime startAt,
        LocalDateTime deadline
    ) {
        if (startAt != null && deadline != null &&
            deadline.isBefore(startAt)) {
            throw new IllegalArgumentException(
                "Deadline cannot be before start date"
            );
        }
    }

    private TaskResponse map(Task task) {

        return new TaskResponse(
            task.getId(),
            task.getTitle(),
            task.getDescription(),
            task.getPriority(),
            task.getStatus(),
            task.getCategory() == null ? null : task.getCategory().getId(),
            task.getCategory() == null ? null : task.getCategory().getName(),
            task.getStartAt(),
            task.getDeadline(),
            task.getCompletedAt(),
            task.getEstimatedMinutes(),
            task.getActualMinutes(),
            task.getCreatedAt()
        );
    }
}