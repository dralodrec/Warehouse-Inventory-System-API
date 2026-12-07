package com.warehouse.api.datastructure;

import com.warehouse.api.entity.Order;

public class OrderNode {

    Order data;
    OrderNode left;
    OrderNode right;

    public OrderNode(Order data) {
        this.data = data;
    }
}
