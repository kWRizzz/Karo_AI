package com.karoai.task.dto;

import java.time.LocalDateTime;

public record CategoryResponse(
    Long id,
    String name,
    String color,
    LocalDateTime createdAt
) {
    
}
