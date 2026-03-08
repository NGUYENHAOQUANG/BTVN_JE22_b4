package com.example.webdemo.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * Represents a product with validation constraints.
 */
public class Product {

    private int id;

    /** Validation: product name must not be blank */
    @NotBlank(message = "Tên sản phẩm không được để trống")
    private String name;

    /** Validation: price must be between 1 and 9999999 */
    @NotNull(message = "Giá sản phẩm không được để trống")
    @Min(value = 1, message = "Giá sản phẩm phải từ 1 đến 9999999")
    @Max(value = 9999999, message = "Giá sản phẩm phải từ 1 đến 9999999")
    private Double price;

    /** Validation: image file name must not exceed 200 characters */
    @Size(max = 200, message = "Tên hình ảnh không quá 200 ký tự")
    private String image;

    private int categoryId;

    public Product() {}

    public Product(int id, String name, Double price, String image, int categoryId) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.image = image;
        this.categoryId = categoryId;
    }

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

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }
}
