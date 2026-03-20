package com.example.orderProcessing.demo.repository;

import com.example.orderProcessing.demo.model.Order;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class InMemoryOrderRepository implements OrderRepository {
    private Map<Integer, Order> orders = new HashMap<>();
    public void save(Order order) {
        orders.put(order.getOrderId(), order);
    }
    public Order findById(int orderId) {
        return orders.get(orderId);
    }



    public List<Order> findAll() {
        return new ArrayList<>(orders.values());
    }


    public void delete(int orderId) {
        orders.remove(orderId);
    }



}

