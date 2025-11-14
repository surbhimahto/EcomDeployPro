package com.yourorg.ecommerce.controller;

import com.yourorg.ecommerce.model.Order;
import com.yourorg.ecommerce.repository.OrderRepository;
import com.yourorg.ecommerce.service.OrderService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;
@Controller
@RequestMapping("/orders")
public class OrderController {
    private final OrderService orderService;
    private final OrderRepository orderRepo;

    public OrderController(OrderService orderService, OrderRepository orderRepo) {
        this.orderService = orderService;
        this.orderRepo = orderRepo;
    }

    @PostMapping("/checkout")
    public String checkout(Authentication auth) {
        String username = auth.getName();
        Order order = orderService.checkout(username); // later replace with logged-in user
//        return "redirect:/orders";
        return "redirect:/payment/" + order.getId();
    }

    @GetMapping
    public String viewOrders(Model model, Authentication auth) {
        String username = auth.getName(); // get logged-in user
        model.addAttribute("orders", orderRepo.findByUsername(username));
        return "orders/list";
    }

}
