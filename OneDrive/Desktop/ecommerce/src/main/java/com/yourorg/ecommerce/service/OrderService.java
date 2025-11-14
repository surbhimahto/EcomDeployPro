package com.yourorg.ecommerce.service;

import com.yourorg.ecommerce.model.*;
import com.yourorg.ecommerce.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {
    private final OrderRepository orderRepo;
    private final CartRepository cartRepo;
    private final ProductRepository productRepo;

    public OrderService(OrderRepository orderRepo, CartRepository cartRepo, ProductRepository productRepo) {
        this.orderRepo = orderRepo;
        this.cartRepo = cartRepo;
        this.productRepo = productRepo;
    }

    @Transactional
    public Order checkout(String username) {
        List<CartItem> cartItems = cartRepo.findByUsername(username);

        if (cartItems.isEmpty()) {
            throw new IllegalStateException("Cart is empty");
        }

        Order order = new Order();
        order.setUsername(username);
        order.setStatus("PENDING");

        List<OrderItem> orderItems = new ArrayList<>();
        for (CartItem ci : cartItems) {
            OrderItem oi = new OrderItem();
            oi.setProduct(ci.getProduct());
            oi.setQuantity(ci.getQuantity());
            oi.setOrder(order);

            // decrease stock
            Product product = ci.getProduct();
            product.setStock(product.getStock() - ci.getQuantity());
            productRepo.save(product);

            orderItems.add(oi);
        }

        order.setItems(orderItems);
        Order savedOrder = orderRepo.save(order);

        // clear cart
        cartRepo.deleteAll(cartItems);

        return savedOrder;
    }
    @Transactional
    public void markAsPaid(Long orderId) {
        Order order = orderRepo.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("Order not found"));
        order.setStatus("PAID");
        orderRepo.save(order);
    }

}
