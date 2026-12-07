package com.warehouse.api.service;

import com.warehouse.api.datastructure.OrderBST;
import com.warehouse.api.dto.OrderRequest;
import com.warehouse.api.entity.*;
import com.warehouse.api.repository.*;

import jakarta.annotation.PostConstruct;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;
    private final OrderItemRepository orderItemRepository;

    private final OrderBST orderBST = new OrderBST();
    private final TransactionTemplate transactionTemplate;

    public OrderService(
            OrderRepository orderRepository,
            CustomerRepository customerRepository,
            ProductRepository productRepository,
            OrderItemRepository orderItemRepository,
            PlatformTransactionManager transactionManager) {

        this.orderRepository = orderRepository;
        this.customerRepository = customerRepository;
        this.productRepository = productRepository;
        this.orderItemRepository = orderItemRepository;

        this.transactionTemplate =
                new TransactionTemplate(transactionManager);
    }

    // Load existing database orders into the BST
    @PostConstruct
    public void initializeBST() {

        for (Order order : orderRepository.findAll()) {
            orderBST.insert(order);
        }
    }

    // GET all orders
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    // POST create order
    public synchronized Order createOrder(OrderRequest request) {

        if (request.priorityLevel() == null
                || request.priorityLevel() < 1
                || request.priorityLevel() > 10) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Priority must be between 1 and 10."
            );
        }

        Order savedOrder = transactionTemplate.execute(status -> {

            Customer customer = customerRepository
                    .findById(request.customerId())
                    .orElseThrow(() ->
                            new ResponseStatusException(
                                    HttpStatus.NOT_FOUND,
                                    "Customer not found."
                            ));

            Order order = new Order(
                    request.orderDate(),
                    request.priorityLevel(),
                    customer
            );

            Order saved = orderRepository.save(order);

            for (OrderRequest.Item item : request.items()) {

                Product product = productRepository
                        .findById(item.productId())
                        .orElseThrow(() ->
                                new ResponseStatusException(
                                        HttpStatus.NOT_FOUND,
                                        "Product not found."
                                ));

                OrderItem orderItem = new OrderItem(
                        item.quantity(),
                        product,
                        saved
                );

                orderItemRepository.save(orderItem);
            }

            return saved;
        });

        // Automatically insert after successful database save
        orderBST.insert(savedOrder);

        return savedOrder;
    }

    // GET orders in ascending priority
    public synchronized List<Order> getInorder() {
        return orderBST.inorder();
    }

    // GET highest priority order
    public synchronized Order getHighest() {

        Order order = orderBST.findHighest();

        if (order == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No orders available."
            );
        }

        return order;
    }

    // GET lowest priority order
    public synchronized Order getLowest() {

        Order order = orderBST.findLowest();

        if (order == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No orders available."
            );
        }

        return order;
    }
}
