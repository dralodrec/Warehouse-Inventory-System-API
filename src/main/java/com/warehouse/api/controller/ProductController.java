package com.warehouse.api.controller;

import com.warehouse.api.dto.ProductRequest;
import com.warehouse.api.entity.Product;
import com.warehouse.api.service.ProductService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Product createProduct(
            @Valid @RequestBody ProductRequest request) {

        return productService.createProduct(request);
    }

    @GetMapping("/sorted")
    public List<Product> getSortedProducts(
            @RequestParam("by") String by) {

        return productService.getSortedProducts(by);
    }
}
