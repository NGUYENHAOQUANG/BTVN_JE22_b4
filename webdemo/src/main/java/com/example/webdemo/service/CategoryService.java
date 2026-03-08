package com.example.webdemo.service;

import com.example.webdemo.model.Category;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Service layer for Category business logic.
 * Uses an in-memory list to simulate a data source.
 */
@Service
public class CategoryService {

    // In-memory data store for categories
    private final List<Category> categoryList = new ArrayList<>();

    public CategoryService() {
        // Pre-load 2 categories as per requirements
        categoryList.add(new Category(1, "Điện thoại"));
        categoryList.add(new Category(2, "Laptop"));
    }

    /**
     * Returns all categories.
     */
    public List<Category> getAllCategories() {
        return categoryList;
    }

    /**
     * Finds a category by its ID.
     *
     * @param id the category ID
     * @return the matching Category or null if not found
     */
    public Category findById(int id) {
        return categoryList.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElse(null);
    }
}
