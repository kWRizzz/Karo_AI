package com.karoai.task.dto;

import com.karoai.task.entity.TaskStatus;

import jakarta.validation.constraints.NotNull;

public record TaskStatusRequest(
    @NotNull 
    TaskStatus status
) {
    
}
