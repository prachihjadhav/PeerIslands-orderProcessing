package com.example.orderProcessing.demo.dto;

import com.example.orderProcessing.demo.model.OrderItem;

import java.util.List;

public class OrderRequest {
    private int orderId;
    private List<OrderItem> orderItems;

    public OrderRequest(int orderId, List<OrderItem> orderItems) {
        this.orderId = orderId;
        this.orderItems = orderItems;

    }

    public int getOrderId() {
        return orderId;

    }
    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }


    public List<OrderItem> getOrderItems() {

        return orderItems;
    }
    public void setOrderItems(List<OrderItem> orderItems) {
        this.orderItems = orderItems;
    }
}
