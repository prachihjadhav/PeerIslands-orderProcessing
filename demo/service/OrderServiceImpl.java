package com.example.orderProcessing.demo.service;

import com.example.orderProcessing.demo.dto.OrderRequest;
import com.example.orderProcessing.demo.model.Order;
import com.example.orderProcessing.demo.model.OrderStatus;
import com.example.orderProcessing.demo.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;

    public OrderServiceImpl(OrderRepository orderRepository) {

        this.orderRepository = orderRepository;
    }

    @Override
    public void createOrder(OrderRequest orderRequest) {
        Order order = new Order(orderRequest.getOrderId(), orderRequest.getOrderItems());
        orderRepository.save(order);
    }

    @Override
    public Order getOrder(int orderId) {

        return orderRepository.findById(orderId);
    }

    @Override


    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @Override
    public List<Order> getOrdersByStatus(OrderStatus status) {
        return orderRepository.findAll().stream().filter(order -> order.getOrderStatus() == status).collect(Collectors.toList());
    }

    @Override
    public void updateOrderStatus(int orderId, OrderStatus status) {
        Order order = orderRepository.findById(orderId);
        if (order != null) {
            order.setOrderStatus(status);
            orderRepository.save(order);
        }
    }

    @Override
    public void cancelOrder(int orderId) {
        Order order = orderRepository.findById(orderId);
        if (order != null && order.getOrderStatus() == OrderStatus.PENDING) {
            order.setOrderStatus(OrderStatus.CANCELED);
        }
        else {
            throw new RuntimeException("Can not cancel this order");
        }
    }


}
