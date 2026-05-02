package com.expense.tracker.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.expense.tracker.exception.ResourceNotFoundException;
import com.expense.tracker.model.Category;
import com.expense.tracker.repository.CategoryRepository;
import com.expense.tracker.service.CategoryService;

import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final @NonNull CategoryRepository categoryRepository;

    @Override
    public Category createCategory(Category category) {
        return categoryRepository.save(category);
    }

    @Override
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    @Override
    public Category getCategoryById(String id) {
        // JAVA 8: Optional with orElseThrow
        return categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));
    }

    @Override
    public Category updateCategory(String id, Category category) {
        Category existingCategory = getCategoryById(id);
        existingCategory.setName(category.getName());
        existingCategory.setIcon(category.getIcon());
        existingCategory.setColor(category.getColor());
        existingCategory.setBudgetLimit(category.getBudgetLimit());
        return categoryRepository.save(existingCategory);
    }

    @Override
    public void deleteCategory(String id) {
        Category category = getCategoryById(id);
        categoryRepository.delete(category);
    }
}
