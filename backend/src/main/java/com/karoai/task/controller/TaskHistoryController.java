
package com.karoai.task.controller;

import com.karoai.task.dto.TaskLogResponse;
import com.karoai.task.service.TaskHistoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/tasks/history")
@RequiredArgsConstructor
public class TaskHistoryController {

    private final TaskHistoryService taskHistoryService;

    @GetMapping
    public Page<TaskLogResponse> getHistory(
        @AuthenticationPrincipal Long userId,
        @RequestParam(required = false) Long taskId,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "20") int size
    ) {
        return taskHistoryService.getHistory(userId, taskId, page, size);
    }
}
