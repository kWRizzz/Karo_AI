package com.karoai.task.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.karoai.exception.ResourceNotFoundException;
import com.karoai.task.dto.CategoryRequest;
import com.karoai.task.dto.CategoryResponse;
import com.karoai.task.entity.Category;
import com.karoai.task.repository.CategoryRepository;
import com.karoai.task.repository.TaskRepository;
import com.karoai.user.entity.User;
import com.karoai.user.repository.UserRepository;

@Service
public class CategoryService {
    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;
    private final TaskRepository taskRepository;
    public CategoryService(
        TaskRepository taskRepository,
        CategoryRepository categoryRepository,
        UserRepository userRepository
    ) {
        this.taskRepository= taskRepository;
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
    }

    @Transactional
    public CategoryResponse create(
        Long userId,
        CategoryRequest request
    ) {
        User user = userRepository.findById(userId)
                            .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        String trimmedName = request.name().trim();
        if (categoryRepository.existsByNameIgnoreCaseAndUser_Id(trimmedName, userId)) {
            throw new IllegalArgumentException("Category already exists");
        }

        Category category = new Category();

        category.setUser(user);
        category.setName(trimmedName);
        category.setColor(request.color());

        return map(categoryRepository.save(category));
    }

    @Transactional(readOnly = true)
    public List<CategoryResponse> getAll(Long userId) {
        return categoryRepository.findAllByUser_Id(userId)
                        .stream()
                        .map(this::map)
                        .toList();
    }

    @Transactional
    public CategoryResponse update(
        Long userId,
        Long categoryId,
        CategoryRequest request
    ) {
        Category category = categoryRepository
            .findByIdAndUser_Id(categoryId, userId)
            .orElseThrow(() ->
                new ResourceNotFoundException("Category not found")
            );

        String trimmedName = request.name().trim();
        boolean duplicate = categoryRepository
            .existsByNameIgnoreCaseAndUser_Id(trimmedName, userId);

        if (duplicate && !category.getName().equalsIgnoreCase(trimmedName)) {
            throw new IllegalArgumentException("Category already exists");
        }

        category.setName(trimmedName);
        category.setColor(request.color());
        return map(categoryRepository.save(category));
    }

    @Transactional
    public void delete(Long userId, Long categoryId) {
        Category category = categoryRepository
            .findByIdAndUser_Id(categoryId, userId)
            .orElseThrow(() ->
                new ResourceNotFoundException("Category not found")
            );
        
        taskRepository.removeCategoryFromTask(userId, categoryId);
        categoryRepository.delete(category);
    }

    private CategoryResponse map(Category category) {
        return new CategoryResponse(
            category.getId(),
            category.getName(),
            category.getColor(),
            category.getCreatedAt()
        );
    }
}
