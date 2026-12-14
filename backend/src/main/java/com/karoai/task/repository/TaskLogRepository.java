package com.karoai.task.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.karoai.task.entity.TaskLog;

public interface TaskLogRepository extends JpaRepository<TaskLog,Long> {
    Page<TaskLog> findAllByUser_IdOrderByCreatedAtDesc(
        Pageable pageable,
        Long userId
    );

    Page<TaskLog> findAllByUser_IdAndTaskIdOrderByCreatedAtDesc(
        Pageable pageable,
        Long userId,
        Long taskId
    );
}
