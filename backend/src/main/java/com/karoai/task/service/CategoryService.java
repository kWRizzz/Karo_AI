package com.karoai.task.service;

import java.util.List;
import java.util.Locale.Category;

import org.springframework.stereotype.Service;

import com.karoai.exception.ResourceNotFoundException;
import com.karoai.task.dto.CategoryRequest;
import com.karoai.task.dto.CategoryResponse;
import com.karoai.task.repository.CategoryRepository;
import com.karoai.user.repository.UserRepository;

import jakarta.transaction.Transactional;
import lombok.experimental.var;


@Service 
public class CategoryService {
    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;
    
    public CategoryService(
        CategoryRepository categoryRepository,
        UserRepository userRepository
    ){
        this.userRepository= userRepository;
        this.categoryRepository= categoryRepository;
    }

    @Transactional 
    public  CategoryResponse create(
        Long userId,
        CategoryRequest request
    ){
        lombok.var user= userRepository.findById(userId)
                            .orElseThrow(()->new ResourceNotFoundException("user not found"));

        if (categoryRepository.existsByNameIgnoreCaseAndUser_Id(request.name().trim(), userId)) {
            throw new  IllegalArgumentException("Category already exist");
        }

        com.karoai.task.entity.Category category= new com.karoai.task.entity.Category();

        category.setUser(user);
        category.setName(request.name().trim());
        category.setColor(request.color());

        return map(categoryRepository.save(category));
    }

    @Transactional (readOnly= true)
    public List<CategoryResponse> getAll(Long userId){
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
    ){
        Category category = categoryRepository
            .findByIdandUser_Id(categoryId, userId)
            .orElseThrow(() ->
                new ResourceNotFoundException("Category not found")
            );
        
        boolean duplicate = categoryRepository
            .existsByNameIgnoreCaseAndUser_Id(request.name().trim(), userId);
        
        if (duplicate && !category.name().equalsIgnoreCase(request.name().trim())) {
            throw new IllegalArgumentException("Category already exists");
        }

        category.name(request.name().trim());
        category.setColor(request.color());
        return map(category);
    }

     @Transactional
    public void delete(Long userId, Long categoryId) {

        Category category = categoryRepository
            .findByIdAndUser_Id(categoryId, userId)
            .orElseThrow(() ->
                new ResourceNotFoundException("Category not found")
            );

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
