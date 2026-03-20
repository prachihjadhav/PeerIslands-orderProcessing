package com.example.orderProcessing.demo.repository;

import com.example.orderProcessing.demo.model.Order;

import java.util.List;

public interface OrderRepository {
    void save(Order order);
    Order findById(int orderId);
    List<Order> findAll();
    void delete(int orderId);
}
