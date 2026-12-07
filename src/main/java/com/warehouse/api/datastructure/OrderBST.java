package com.warehouse.api.datastructure;

import com.warehouse.api.entity.Order;

import java.util.ArrayList;
import java.util.List;

public class OrderBST {

    private OrderNode root;

    // Insert an order into the BST
    public void insert(Order order) {
        root = insertRecursive(root, order);
    }

    private OrderNode insertRecursive(
            OrderNode current, Order order) {

        if (current == null) {
            return new OrderNode(order);
        }

        if (order.getPriorityLevel()
                < current.data.getPriorityLevel()) {

            current.left =
                    insertRecursive(current.left, order);

        } else {

            // Higher or equal priorities go right
            current.right =
                    insertRecursive(current.right, order);
        }

        return current;
    }

    // Return orders in ascending priority
    public List<Order> inorder() {

        List<Order> orders = new ArrayList<>();

        inorderRecursive(root, orders);

        return orders;
    }

    private void inorderRecursive(
            OrderNode node, List<Order> orders) {

        if (node == null) {
            return;
        }

        inorderRecursive(node.left, orders);

        orders.add(node.data);

        inorderRecursive(node.right, orders);
    }

    // Find the highest priority
    public Order findHighest() {

        if (root == null) {
            return null;
        }

        OrderNode current = root;

        while (current.right != null) {
            current = current.right;
        }

        return current.data;
    }

    // Find the lowest priority
    public Order findLowest() {

        if (root == null) {
            return null;
        }

        OrderNode current = root;

        while (current.left != null) {
            current = current.left;
        }

        return current.data;
    }
}
