package com.example.webdemo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * JPA Entity mapped to the 'product' table in the 'e-commerce' database.
 * Uses @ManyToOne to define the FK relationship with the 'category' table.
 */
@Entity
@Table(name = "product")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    /** Validation: product name must not be blank */
    @NotBlank(message = "Tên sản phẩm không được để trống")
    @Column(name = "name", nullable = false)
    private String name;

    /** Validation: price must be at least 1 */
    @NotNull(message = "Giá sản phẩm không được để trống")
    @Min(value = 1, message = "Giá sản phẩm phải lớn hơn 0")
    @Column(name = "price", nullable = false)
    private Double price;

    /** Validation: image file name must not exceed 200 characters */
    @Size(max = 200, message = "Tên hình ảnh không quá 200 ký tự")
    @Column(name = "image")
    private String image;

    /**
     * Many products belong to one category.
     * Maps to column 'category_id' in the 'product' table (FK to 'category').
     * LAZY fetch: only load Category when explicitly accessed, not on every query.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private Category category;

    public Product() {}

    // ─── Getters & Setters ──────────────────────────────────────────────

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }
}
