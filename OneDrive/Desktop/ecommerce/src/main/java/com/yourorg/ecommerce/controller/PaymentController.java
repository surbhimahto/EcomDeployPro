package com.yourorg.ecommerce.controller;

import com.yourorg.ecommerce.service.OrderService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/payment")
public class PaymentController {

    private final OrderService orderService;

    public PaymentController(OrderService orderService) {
        this.orderService = orderService;
    }

    // Show mock payment page
    @GetMapping("/{orderId}")
    public String showPaymentPage(@PathVariable Long orderId, Model model) {
        model.addAttribute("orderId", orderId);
        return "payment/mock-payment";
    }

    // Handle "payment success"
    @PostMapping("/{orderId}/success")
    public String paymentSuccess(@PathVariable Long orderId) {
        orderService.markAsPaid(orderId);
        return "redirect:/orders";
    }
}
