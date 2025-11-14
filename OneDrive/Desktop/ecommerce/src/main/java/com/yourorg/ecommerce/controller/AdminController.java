package com.yourorg.ecommerce.controller;

import com.yourorg.ecommerce.model.Product;
import com.yourorg.ecommerce.repository.ProductRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final ProductRepository productRepo;

    public AdminController(ProductRepository productRepo) {
        this.productRepo = productRepo;
    }

    // Admin Home
    @GetMapping
    public String adminHome(Model model) {
        model.addAttribute("products", productRepo.findAll());
        return "admin/dashboard";
    }

    // Show Add Product Form
    @GetMapping("/products/add")
    public String showAddForm(Model model) {
        model.addAttribute("product", new Product());
        return "admin/add-product";
    }

    // Save Product
    @PostMapping("/products/add")
    public String addProduct(@ModelAttribute Product product) {
        productRepo.save(product);
        return "redirect:/admin";
    }

    // Show Edit Product Form
    @GetMapping("/products/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Product product = productRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid product Id:" + id));
        model.addAttribute("product", product);
        return "admin/edit-product";
    }

    // Update Product
    @PostMapping("/products/edit/{id}")
    public String updateProduct(@PathVariable Long id, @ModelAttribute Product product) {
        product.setId(id);
        productRepo.save(product);
        return "redirect:/admin";
    }

    // Delete Product
    @GetMapping("/products/delete/{id}")
    public String deleteProduct(@PathVariable Long id) {
        productRepo.deleteById(id);
        return "redirect:/admin";
    }
}
