package com.karoai.task.repository;

import com.karoai.task.entity.TaskLog;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskLogRepository extends JpaRepository<TaskLog, Long> {

    Page<TaskLog> findAllByUser_IdOrderByCreatedAtDesc(
        Long userId, Pageable pageable
    );

    Page<TaskLog> findAllByUser_IdAndTaskIdOrderByCreatedAtDesc(
        Long userId, Long taskId, Pageable pageable
    );
}