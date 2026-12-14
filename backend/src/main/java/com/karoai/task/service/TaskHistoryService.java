
package com.karoai.task.service;

import com.karoai.task.dto.TaskLogResponse;
import com.karoai.task.entity.TaskLog;
import com.karoai.task.repository.TaskLogRepository;
import com.karoai.user.entity.User;
import com.karoai.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class TaskHistoryService {
    private final TaskLogRepository taskLogRepository;
    private final UserRepository userRepository;

    public void log(
        Long userId,
        Long taskId,
        String action,
        String details
    ){
        User user= userRepository.findById(taskId)
            .orElseThrow(()->new IllegalArgumentException("user not foung"));
        TaskLog log= TaskLog.builder()
            .user(user)
            .taskId(taskId)
            .action(action)
            .details(details)
            .build();
        taskLogRepository.save(log);
    }
    @org.springframework.transaction.annotation.Transactional(readOnly = true)
    public Page<TaskLogResponse> getHistory(
        Long userId, Long taskId, int page, int size
    ) {
        Pageable pageable = PageRequest.of(
            Math.max(page, 0),
            Math.min(Math.max(size, 1), 50)
        );

        Page<TaskLog> logs = taskId == null
            ? taskLogRepository.findAllByUser_IdOrderByCreatedAtDesc(
                userId, pageable
            )
            : taskLogRepository.findAllByUser_IdAndTaskIdOrderByCreatedAtDesc(
                userId, taskId, pageable
            );

        return logs.map(log -> new TaskLogResponse(
            log.getId(),
            log.getTaskId(),
            log.getAction(),
            log.getDetails(),
            log.getCreatedAt()
        ));
    }
}
