package com.karoai.task.repository;

import java.util.List;
import java.util.Optional;
import java.util.Locale.Category;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category,Long> {
    List<Category> findAllByUser_Id(Long userId);

    Optional<Category> findByIdandUser_Id(Long id, Long userId);
    boolean existsByNameIgnoreCaseAndUser_Id(
        String name, Long userId
    );
}
