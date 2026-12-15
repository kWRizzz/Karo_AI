package com.karoai.task.dto;

import java.time.LocalDateTime;

public record TimerResponse(
        Long id,
        Long taskId,
        LocalDateTime startedAt,
        LocalDateTime endedAt,
        Integer durationMinutes,
        boolean running

) {

}
