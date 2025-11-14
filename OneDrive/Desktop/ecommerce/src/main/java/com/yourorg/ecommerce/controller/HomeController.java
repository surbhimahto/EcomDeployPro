package com.yourorg.ecommerce.controller;

import com.yourorg.ecommerce.model.Product;
import com.yourorg.ecommerce.repository.ProductRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class HomeController {

    private final ProductRepository productRepo;

    public HomeController(ProductRepository productRepo) {
        this.productRepo = productRepo;
    }

    // Maps both "/" and "/homepage" to the home page
    @GetMapping({"/", "/homepage"})
    public String homePage(Model model) {
        List<Product> products = productRepo.findAll();
        model.addAttribute("products", products); // send product list to template
        return "home"; // Thymeleaf template name
    }
}
