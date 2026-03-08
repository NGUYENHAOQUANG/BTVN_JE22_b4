package com.example.webdemo.service;

import com.example.webdemo.model.Product;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Service layer for Product business logic.
 * Handles CRUD operations and image upload.
 */
@Service
public class ProductService {

    // In-memory data store for products
    private final List<Product> productList = new ArrayList<>();
    private int nextId = 1;

    // Directory to save uploaded images (relative to working directory)
    private static final String UPLOAD_DIR = "src/main/resources/static/uploads/";

    public ProductService() {
        // Pre-load some sample products
        productList.add(new Product(nextId++, "Laptop 1", 30000.0, "laptop1.jpg", 2));
        productList.add(new Product(nextId++, "Điện thoại 1", 20000.0, "phone1.jpg", 1));
    }

    // ─── Read ────────────────────────────────────────────────────────────

    /**
     * Returns all products.
     */
    public List<Product> getAllProducts() {
        return productList;
    }

    /**
     * Finds a product by its ID.
     *
     * @param id the product ID
     * @return the matching Product or null if not found
     */
    public Product findById(int id) {
        return productList.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }

    // ─── Create ──────────────────────────────────────────────────────────

    /**
     * Adds a new product to the list.
     * If an image file is provided, saves it to the upload directory.
     *
     * @param product   the product to add
     * @param imageFile the uploaded image file (can be empty)
     * @throws IOException if file saving fails
     */
    public void addProduct(Product product, MultipartFile imageFile) throws IOException {
        String imageName = handleImageUpload(imageFile, null);
        product.setImage(imageName);
        product.setId(nextId++);
        productList.add(product);
    }

    // ─── Update ──────────────────────────────────────────────────────────

    /**
     * Updates an existing product.
     * If a new image is provided, replaces the old image name.
     *
     * @param updatedProduct the product with updated values
     * @param imageFile      the new image file (can be empty)
     * @throws IOException if file saving fails
     */
    public void updateProduct(Product updatedProduct, MultipartFile imageFile) throws IOException {
        for (int i = 0; i < productList.size(); i++) {
            if (productList.get(i).getId() == updatedProduct.getId()) {
                String existingImage = productList.get(i).getImage();
                String imageName = handleImageUpload(imageFile, existingImage);
                updatedProduct.setImage(imageName);
                productList.set(i, updatedProduct);
                return;
            }
        }
    }

    // ─── Delete ──────────────────────────────────────────────────────────

    /**
     * Deletes a product by its ID.
     *
     * @param id the product ID to delete
     */
    public void deleteProduct(int id) {
        productList.removeIf(p -> p.getId() == id);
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

        // Create upload directory if it doesn't exist
        Path uploadPath = Paths.get(UPLOAD_DIR);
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
