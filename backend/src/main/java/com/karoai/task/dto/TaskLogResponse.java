package com.karoai.task.dto;

import java.time.LocalDateTime;

public record TaskLogResponse(
        Long id,
        Long taskId,
        String action,
        String details,
        LocalDateTime createdAt) {

}
