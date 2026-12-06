package com.warehouse.api.service;

import com.warehouse.api.algorithm.InsertionSort;
import com.warehouse.api.dto.ProductRequest;
import com.warehouse.api.entity.Product;
import com.warehouse.api.repository.ProductRepository;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.Comparator;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product createProduct(ProductRequest request) {

        if (!Double.isFinite(request.price())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Price must be a finite number."
            );
        }

        Product product = new Product(
                request.name().trim(),
                request.price(),
                request.stock()
        );

        return productRepository.save(product);
    }

    public List<Product> getSortedProducts(String by) {

        Comparator<Product> comparator = switch (by.toLowerCase(java.util.Locale.ROOT)) {

            case "price" ->
                    Comparator.comparingDouble(Product::getPrice);

            case "stock" ->
                    Comparator.comparingInt(Product::getStock);

            default ->
                    throw new ResponseStatusException(
                            HttpStatus.BAD_REQUEST,
                            "Sorting must be by price or stock."
                    );
        };

        return InsertionSort.sort(
                productRepository.findAll(),
                comparator
        );
    }
}
