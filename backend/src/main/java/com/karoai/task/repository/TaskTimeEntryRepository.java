package com.karoai.task.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.karoai.task.entity.TaskTimeEntry;

public interface TaskTimeEntryRepository extends JpaRepository<TaskTimeEntry,Long> {
    
    Optional<TaskTimeEntry> findFirstByTask_IdAndUser_IdAndEndedAtIsNull(
        Long taskId,
        Long userId
    );

    List<TaskTimeEntry> findAllByTask_IdAndUser_IdOrderByStartedAtDesc(
        Long taskId,
        Long userId
    );

    boolean existsByTask_IdAndUser_IdAndEndedAtIsNull(
        Long userId,
        Long taskId
    );
}
