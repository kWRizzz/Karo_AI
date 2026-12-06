package com.karoai.task.dto;

import java.time.LocalDateTime;

import com.karoai.task.entity.TaskPriority;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateTaskRequest(
        @NotBlank @Size(max = 255) String title,

        String description,

        TaskPriority priority,

        Long categoryId,

        LocalDateTime startAt,

        LocalDateTime deadline,

        @Min(1) Integer estimatedMinutes,

        @Min(0) Integer actualMinutes) {

}
