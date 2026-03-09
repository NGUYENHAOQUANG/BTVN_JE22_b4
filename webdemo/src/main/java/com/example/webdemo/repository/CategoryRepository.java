package com.example.webdemo.repository;

import com.example.webdemo.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * JPA Repository for Category entity.
 * Provides built-in CRUD operations via Spring Data JPA.
 */
@Repository
public interface CategoryRepository extends JpaRepository<Category, Integer> {
}
