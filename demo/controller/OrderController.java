package com.example.orderProcessing.demo.controller;

import com.example.orderProcessing.demo.dto.OrderRequest;
import com.example.orderProcessing.demo.model.Order;
import com.example.orderProcessing.demo.model.OrderStatus;
import com.example.orderProcessing.demo.service.OrderService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private OrderService service;

    public OrderController(OrderService service) {

        this.service = service;
    }

    //create order
    @PostMapping
    @Tag(name = "Create Orders")
    public String createOrder(@RequestBody OrderRequest request) {
        service.createOrder(request);
        return "Order Created";
    }

    //read order
    @GetMapping("/{id}")
    @Tag(name = "Read all Orders")
    public Order getOrder(@PathVariable String id) {

        return service.getOrder(Integer.parseInt(id));
    }

    //List all orders
    @GetMapping
    @Tag(name = "List all Orders(FILTER)")
    public List<Order> getAllOrders() {
        return service.getAllOrders();

    }
@GetMapping("/Status")
@Tag(name="Filter API")
public List<Order> getOrderStatus(@RequestParam OrderStatus orderStatus) {
        return service.getOrdersByStatus(orderStatus);

}
    //update
    @PutMapping("/{id}")
    @Tag(name = "Status updating")
    public String updateStatus(@PathVariable int id, @RequestParam OrderStatus status) {
        service.updateOrderStatus(id, status);
        return "Order Updated";
    }

    //cancel
    @DeleteMapping("/{id}")
    @Tag(name = "Status Deleting")
    public String deleteOrder(@PathVariable int id) {
        service.cancelOrder(id);
        return "Order Cancelled";
    }
}
