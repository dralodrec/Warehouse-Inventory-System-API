
package com.warehouse.api;

import com.warehouse.api.algorithm.InsertionSort;
import com.warehouse.api.datastructure.OrderBST;
import com.warehouse.api.entity.Customer;
import com.warehouse.api.entity.Order;
import com.warehouse.api.entity.Product;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class WarehouseAlgorithmsTest {

    private Order createOrder(int priority) {

        Customer customer = new Customer(
                "Test Customer",
                "test@example.com"
        );

        return new Order(
                LocalDate.of(2026, 12, 7),
                priority,
                customer
        );
    }

    // TEST 1: BST insertion, traversal and duplicates
    @Test
    void testBSTInorderTraversal() {

        OrderBST bst = new OrderBST();

        bst.insert(createOrder(5));
        bst.insert(createOrder(2));
        bst.insert(createOrder(9));
        bst.insert(createOrder(1));
        bst.insert(createOrder(5));

        List<Integer> actual = bst.inorder()
                .stream()
                .map(Order::getPriorityLevel)
                .toList();

        List<Integer> expected =
                List.of(1, 2, 5, 5, 9);

        assertEquals(expected, actual);
        assertEquals(5, bst.inorder().size());
    }

    // TEST 2: Highest and lowest priority
    @Test
    void testBSTHighestAndLowest() {

        OrderBST bst = new OrderBST();

        bst.insert(createOrder(5));
        bst.insert(createOrder(9));
        bst.insert(createOrder(2));
        bst.insert(createOrder(1));

        assertEquals(
                9,
                bst.findHighest().getPriorityLevel()
        );

        assertEquals(
                1,
                bst.findLowest().getPriorityLevel()
        );
    }

    // TEST 3: Manual insertion sort
    @Test
    void testInsertionSort() {

        Product p1 = new Product("Drill", 150.0, 15);
        Product p2 = new Product("Gloves", 10.0, 100);
        Product p3 = new Product("Toolbox", 60.0, 30);

        List<Product> products = List.of(p1, p2, p3);

        List<Product> sortedByPrice =
                InsertionSort.sort(
                        products,
                        Comparator.comparingDouble(
                                Product::getPrice
                        )
                );

        List<Product> sortedByStock =
                InsertionSort.sort(
                        products,
                        Comparator.comparingInt(
                                Product::getStock
                        )
                );

        assertEquals(
                List.of(p2, p3, p1),
                sortedByPrice
        );

        assertEquals(
                List.of(p1, p3, p2),
                sortedByStock
        );

        // Verify that the original list remains unchanged
        assertEquals(List.of(p1, p2, p3), products);
    }
}
