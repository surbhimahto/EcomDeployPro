package com.yourorg.ecommerce.controller;

import com.yourorg.ecommerce.model.CartItem;
import com.yourorg.ecommerce.model.Product;
import com.yourorg.ecommerce.repository.CartRepository;
import com.yourorg.ecommerce.repository.ProductRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cart")
public class CartController {
    private final CartRepository cartRepo;
    private final ProductRepository productRepo;

    public CartController(CartRepository cartRepo, ProductRepository productRepo) {
        this.cartRepo = cartRepo;
        this.productRepo = productRepo;
    }

    @PostMapping("/add/{id}")
    public String addToCart(@PathVariable Long id, Authentication auth) {
        String username = auth.getName(); // get logged-in user's username

        Product product = productRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        CartItem item = new CartItem();
        item.setProduct(product);
        item.setQuantity(1);
        item.setUsername(username); // save username dynamically

        cartRepo.save(item);

        return "redirect:/cart";
    }

    @GetMapping
    public String viewCart(Model model, Authentication auth) {
        String username = auth.getName(); // get logged-in user's username
        model.addAttribute("items", cartRepo.findByUsername(username));
        return "cart/view";
    }


}
