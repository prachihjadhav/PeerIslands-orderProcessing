package com.example.orderProcessing.demo.scheduler;

import com.example.orderProcessing.demo.model.Order;
import com.example.orderProcessing.demo.model.OrderStatus;
import com.example.orderProcessing.demo.service.OrderService;
import org.springframework.scheduling.annotation.Scheduled;

import java.util.List;

public class orderScheduler {
    private final OrderService service;

    public orderScheduler(OrderService service) {
        this.service = service;
    }

    //5 mins scheduled
    @Scheduled(fixedRate = 300000)
    public void updatePendingOrders() {
        List<Order> orders = service.getAllOrders();

        for (Order order : orders)
            if (order.getOrderStatus() == OrderStatus.PENDING) {
                order.setOrderStatus(OrderStatus.PROCESSING);
            }
    }
   //Print the statement like Sheduler executed: Updated Peding--> Processing in sysout
    System.Logger logger = System.getLogger("Sheduler executed: Updated Peding--> Processing");

}

