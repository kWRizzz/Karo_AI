package com.karoai.task.dto;

import java.time.LocalDateTime;

import com.karoai.task.entity.TaskPriority;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateTaskRequest(
    @NotBlank 
    @Size (max = 255)
    String title,

    String description,
    TaskPriority priority,
    Long categoryId,
    LocalDateTime startAt,
    LocalDateTime deadLine,

    @Min (1)
    Integer estimatedMiutes
) {
    
}
