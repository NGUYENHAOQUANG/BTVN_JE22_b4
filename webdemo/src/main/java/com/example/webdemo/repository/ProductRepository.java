package com.example.webdemo.repository;

import com.example.webdemo.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * JPA Repository for Product entity.
 * Provides built-in CRUD operations via Spring Data JPA.
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {
}
