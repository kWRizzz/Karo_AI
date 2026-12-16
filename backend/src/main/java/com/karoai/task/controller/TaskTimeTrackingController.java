package com.karoai.task.controller;

import java.util.List;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.karoai.task.dto.TimerResponse;
import com.karoai.task.service.TaskTimeTrackingService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/tasks/{taskId}/timer")
@RequiredArgsConstructor
public class TaskTimeTrackingController {
    private final TaskTimeTrackingService trackingService;

    @PostMapping("/start")
    public TimerResponse start(
        @AuthenticationPrincipal Long userId,
        @PathVariable Long taskId
    ){
        return trackingService.start(userId, taskId);
    }

    @PostMapping("/stop")
    public TimerResponse stop(
        @AuthenticationPrincipal Long userId,
        @PathVariable Long taskId
    ){
        return trackingService.stop(userId, taskId);
    }

    @GetMapping
    public List<TimerResponse> getEntries(
        @AuthenticationPrincipal Long userId,
        @PathVariable Long taskId
    ){
        return trackingService.getEntries(userId, taskId);
    }
}
