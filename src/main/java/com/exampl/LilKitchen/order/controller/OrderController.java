package com.exampl.LilKitchen.order.controller;

import com.exampl.LilKitchen.order.entity.Order;
import com.exampl.LilKitchen.order.entity.OrderStatus;
import com.exampl.LilKitchen.order.repository.OrderRepository;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderRepository repository;

    public OrderController(OrderRepository repository) {
        this.repository = repository;
    }


    @GetMapping
    public List<Order> getAll() {
        return repository.findAll();
    }


    @PostMapping
    public Order create(@RequestBody Order order) {
        order.setId(null);
        order.setStatus(OrderStatus.PENDING);
        order.setCreatedAt(LocalDateTime.now());
        return repository.save(order);
    }
}