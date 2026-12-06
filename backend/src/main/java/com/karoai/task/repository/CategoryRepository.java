package com.karoai.task.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.karoai.task.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    List<Category> findAllByUser_Id(Long userId);

    Optional<Category> findByIdAndUser_Id(Long id, Long userId);

    boolean existsByNameIgnoreCaseAndUser_Id(
        String name, Long userId
    );
}
