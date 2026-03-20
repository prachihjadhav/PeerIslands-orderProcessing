package com.example.orderProcessing.demo.service;

import com.example.orderProcessing.demo.dto.OrderRequest;
import com.example.orderProcessing.demo.model.Order;
import com.example.orderProcessing.demo.model.OrderStatus;

import java.util.List;

public interface OrderService {
    void createOrder(OrderRequest orderRequest);

    Order getOrder(int orderId);

    List<Order> getAllOrders();

    List<Order> getOrdersByStatus(OrderStatus status);

    void updateOrderStatus(int orderId, OrderStatus status);

    void cancelOrder(int orderId);


}
