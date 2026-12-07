package com.warehouse.api.controller;

import com.warehouse.api.dto.OrderRequest;
import com.warehouse.api.entity.Order;
import com.warehouse.api.service.OrderService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Order createOrder(
            @Valid @RequestBody OrderRequest request) {

        return orderService.createOrder(request);
    }

    @GetMapping("/priority/inorder")
    public List<Order> getInorder() {
        return orderService.getInorder();
    }

    @GetMapping("/priority/highest")
    public Order getHighest() {
        return orderService.getHighest();
    }

    @GetMapping("/priority/lowest")
    public Order getLowest() {
        return orderService.getLowest();
    }
}
