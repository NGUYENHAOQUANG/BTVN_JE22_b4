package com.example.webdemo.service;

import com.example.webdemo.model.Product;
import com.example.webdemo.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;

/**
 * Service layer for Product business logic.
 * Uses JPA Repository to interact with the MySQL database.
 */
@Service
public class ProductService {

    private final ProductRepository productRepository;

    // Absolute path to save uploaded images, injected from application.properties
    @Value("${app.upload.dir:${user.dir}/uploads}")
    private String uploadDir;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    /**
     * Returns the upload directory path for use in WebMvcConfig.
     */
    public String getUploadDir() {
        return uploadDir;
    }

    // ─── Read ────────────────────────────────────────────────────────────

    /**
     * Returns all products from the database.
     */
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    /**
     * Finds a product by its ID from the database.
     *
     * @param id the product ID
     * @return the matching Product or null if not found
     */
    public Product findById(int id) {
        return productRepository.findById(id).orElse(null);
    }

    // ─── Create ──────────────────────────────────────────────────────────

    /**
     * Saves a new product to the database.
     *
     * @param product   the product to add (category must be set before calling)
     * @param imageFile the uploaded image file (can be empty)
     * @throws IOException if file saving fails
     */
    public void addProduct(Product product, MultipartFile imageFile) throws IOException {
        String imageName = handleImageUpload(imageFile, null);
        product.setImage(imageName);
        productRepository.save(product);
    }

    // ─── Update ──────────────────────────────────────────────────────────

    /**
     * Updates an existing product in the database.
     *
     * @param updatedProduct the product with updated values (category must be set)
     * @param imageFile      the new image file (can be empty)
     * @throws IOException if file saving fails
     */
    public void updateProduct(Product updatedProduct, MultipartFile imageFile) throws IOException {
        Product existing = productRepository.findById(updatedProduct.getId()).orElse(null);
        String existingImage = (existing != null) ? existing.getImage() : null;
        String imageName = handleImageUpload(imageFile, existingImage);
        updatedProduct.setImage(imageName);
        productRepository.save(updatedProduct);
    }

    // ─── Delete ──────────────────────────────────────────────────────────

    /**
     * Deletes a product by its ID from the database.
     *
     * @param id the product ID to delete
     */
    public void deleteProduct(int id) {
        productRepository.deleteById(id);
    }

    // ─── Image Upload Helper ─────────────────────────────────────────────

    /**
     * Saves uploaded image to the static/uploads directory.
     * Returns the saved filename, or the existing filename if no new file is provided.
     *
     * @param imageFile     the uploaded file
     * @param existingImage the current image name to keep if no new file
     * @return final image filename
     * @throws IOException if saving fails
     */
    private String handleImageUpload(MultipartFile imageFile, String existingImage) throws IOException {
        // If no file uploaded or file is empty, keep existing
        if (imageFile == null || imageFile.isEmpty()) {
            return existingImage != null ? existingImage : "";
        }

        // Create upload directory (absolute path outside classpath) if it doesn't exist
        Path uploadPath = Paths.get(uploadDir);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        // Generate a unique filename to avoid collisions
        String originalFilename = imageFile.getOriginalFilename();
        String uniqueFilename = UUID.randomUUID() + "_" + originalFilename;

        Path filePath = uploadPath.resolve(uniqueFilename);
        Files.copy(imageFile.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

        return uniqueFilename;
    }
}
