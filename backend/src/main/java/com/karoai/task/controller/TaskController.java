package com.karoai.task.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.karoai.task.dto.CreateTaskRequest;
import com.karoai.task.dto.TaskResponse;
import com.karoai.task.dto.TaskStatusRequest;
import com.karoai.task.dto.UpdateTaskRequest;
import com.karoai.task.entity.TaskStatus;
import com.karoai.task.service.TaskService;

import jakarta.validation.Valid;

@RestController 
@RequestMapping ("/api/v1/tasks")
public class TaskController {
    private final TaskService taskService;

    public TaskController(
        TaskService taskService
    ){
        this.taskService=taskService;
    }

    @PostMapping 
    public ResponseEntity<TaskResponse> create(
        @AuthenticationPrincipal Long userId,
        @Valid @RequestBody CreateTaskRequest request
    ){
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(taskService.create(userId, request));
    }

    @GetMapping 
    public ResponseEntity<Page<TaskResponse>> getAll(
        @AuthenticationPrincipal Long userId,
        @RequestParam (required = false) TaskStatus status,
        @RequestParam (defaultValue = "0") int page
    ){
        return ResponseEntity.ok(
            taskService.getAll(userId, status, page, page)
        );
    }

    @GetMapping ("{id}")
    public ResponseEntity<TaskResponse> getById(
        @AuthenticationPrincipal Long userId,
        @PathVariable Long id
    ){
        return ResponseEntity.ok(taskService.getById(userId, id));
    }

    @GetMapping ("{id}")
    public ResponseEntity<TaskResponse> update(
        @AuthenticationPrincipal Long userId,
        @PathVariable Long id,
        @Valid @RequestBody UpdateTaskRequest request
    ){
        return ResponseEntity.ok(
          taskService.update(userId, id, request)  
        );
    }

    @PatchMapping ("/{id}/status")
    public ResponseEntity<TaskResponse> updateStatus(
        @AuthenticationPrincipal Long userId,
        @PathVariable Long id,
        @Valid @RequestBody TaskStatusRequest request
    ){
        return ResponseEntity.ok(
            taskService.updateStatus(userId, id, request)
        );
    }

    @DeleteMapping ("{/id}")
    public ResponseEntity<Void> delte(
        @AuthenticationPrincipal Long userId,
        @PathVariable Long id
    ){
        taskService.delete(userId, id);
        return ResponseEntity.noContent().build();
    }
}
