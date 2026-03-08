package com.example.webdemo.controller;

import com.example.webdemo.model.Product;
import com.example.webdemo.service.CategoryService;
import com.example.webdemo.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

/**
 * MVC Controller handling all product-related HTTP requests.
 * Routes under /products
 */
@Controller
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;
    private final CategoryService categoryService;

    // Constructor injection (best practice over @Autowired on field)
    public ProductController(ProductService productService, CategoryService categoryService) {
        this.productService = productService;
        this.categoryService = categoryService;
    }

    // ─── List ────────────────────────────────────────────────────────────

    /**
     * GET /products → Display all products.
     */
    @GetMapping
    public String listProducts(Model model) {
        model.addAttribute("products", productService.getAllProducts());
        model.addAttribute("categories", categoryService.getAllCategories());
        return "product/products";
    }

    // ─── Create ──────────────────────────────────────────────────────────

    /**
     * GET /products/create → Show the create product form.
     */
    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("categories", categoryService.getAllCategories());
        return "product/create";
    }

    /**
     * POST /products/create → Handle form submission with validation.
     */
    @PostMapping("/create")
    public String createProduct(
            @Valid @ModelAttribute("product") Product product,
            BindingResult bindingResult,
            @RequestParam("imageFile") MultipartFile imageFile,
            Model model) throws IOException {

        // Validate image filename length from the uploaded file
        if (!imageFile.isEmpty() && imageFile.getOriginalFilename() != null
                && imageFile.getOriginalFilename().length() > 200) {
            bindingResult.rejectValue("image", "size", "Tên hình ảnh không quá 200 ký tự");
        }

        // If validation errors, redisplay form with error messages
        if (bindingResult.hasErrors()) {
            model.addAttribute("categories", categoryService.getAllCategories());
            return "product/create";
        }

        productService.addProduct(product, imageFile);
        return "redirect:/products";
    }

    // ─── Edit ────────────────────────────────────────────────────────────

    /**
     * GET /products/edit/{id} → Show the edit product form pre-filled with data.
     */
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable int id, Model model) {
        Product product = productService.findById(id);
        if (product == null) {
            return "redirect:/products";
        }
        model.addAttribute("product", product);
        model.addAttribute("categories", categoryService.getAllCategories());
        return "product/edit";
    }

    /**
     * POST /products/edit/{id} → Handle edit form submission with validation.
     */
    @PostMapping("/edit/{id}")
    public String updateProduct(
            @PathVariable int id,
            @Valid @ModelAttribute("product") Product product,
            BindingResult bindingResult,
            @RequestParam("imageFile") MultipartFile imageFile,
            Model model) throws IOException {

        // Set the ID from path variable since hidden field may not always bind
        product.setId(id);

        // Validate image filename length from the uploaded file
        if (!imageFile.isEmpty() && imageFile.getOriginalFilename() != null
                && imageFile.getOriginalFilename().length() > 200) {
            bindingResult.rejectValue("image", "size", "Tên hình ảnh không quá 200 ký tự");
        }

        // If validation errors, redisplay form with error messages
        if (bindingResult.hasErrors()) {
            model.addAttribute("categories", categoryService.getAllCategories());
            return "product/edit";
        }

        productService.updateProduct(product, imageFile);
        return "redirect:/products";
    }

    // ─── Delete ──────────────────────────────────────────────────────────

    /**
     * GET /products/delete/{id} → Delete a product and redirect to list.
     */
    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable int id) {
        productService.deleteProduct(id);
        return "redirect:/products";
    }
}
