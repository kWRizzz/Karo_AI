package com.karoai.task.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.karoai.task.entity.Task;
import com.karoai.task.entity.TaskStatus;

public interface TaskRepository extends JpaRepository<Task,Long>{
    Page<Task> findAllByUser_Id(Long userId, Pageable pageable);
    Page<Task> findAllByUser_IdAndStatus(
        Long userId,
        TaskStatus status,
        Pageable pageable
    );

    Optional<Task> findByIdAndUser_Id(
        Long id, 
        Long userId
    );

    @Modifying 
    @Query("""
    UPDATE Task t
    SET t.category = null
    WHERE t.category.id = :categoryId
    AND t.user.id = :userId
    """)
    void removeCategoryFromTask(
        @Param ("userId") Long userId,
        @Param ("categoryId") Long categoryId
    );
}
