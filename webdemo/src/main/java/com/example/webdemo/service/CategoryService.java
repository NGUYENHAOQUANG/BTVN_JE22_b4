package com.example.webdemo.service;

import com.example.webdemo.model.Category;
import com.example.webdemo.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service layer for Category business logic.
 * Uses JPA Repository to interact with the MySQL database.
 */
@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    /**
     * Returns all categories from the database.
     */
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    /**
     * Finds a category by its ID from the database.
     *
     * @param id the category ID
     * @return the matching Category or null if not found
     */
    public Category findById(int id) {
        return categoryRepository.findById(id).orElse(null);
    }
}
