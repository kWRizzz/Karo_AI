package com.karoai.task.dto;

import java.time.LocalDateTime;

import com.karoai.task.entity.TaskPriority;
import com.karoai.task.entity.TaskStatus;

public record TaskResponse(
    Long id,
    String title,
    String description,
    TaskPriority priority,
    TaskStatus status,
    Long categoryId,
    String categoryName,
    LocalDateTime startAt,
    LocalDateTime deadLine,
    LocalDateTime completedAt,
    Integer estimatedMinutes,
    Integer actualMinutes,
    LocalDateTime createdAt
) {
    
}
