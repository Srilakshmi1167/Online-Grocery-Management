package com.klu.springmvc.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.klu.springmvc.entity.Order;
import com.klu.springmvc.service.OrderService;

@RestController
@RequestMapping("/orders")
@CrossOrigin
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    // Create order
    @PostMapping
    public Order createOrder(
            @RequestBody Order order) {

        return service.createOrder(order);
    }

    // Get all orders
    @GetMapping
    public List<Order> getAllOrders() {

        return service.getAllOrders();
    }

    // Get order by ID
    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(
            @PathVariable Long id) {

        return service.getOrderById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Get orders by user
    @GetMapping("/user/{userId}")
    public List<Order> getOrdersByUser(
            @PathVariable Long userId) {

        return service.getOrdersByUser(userId);
    }

    // Get orders by product
    @GetMapping("/product/{productId}")
    public List<Order> getOrdersByProduct(
            @PathVariable Long productId) {

        return service.getOrdersByProduct(productId);
    }

    // Get orders by status
    @GetMapping("/status/{status}")
    public List<Order> getOrdersByStatus(
            @PathVariable String status) {

        return service.getOrdersByStatus(status);
    }

    // Update order status
    @PutMapping("/{id}/status")
    public ResponseEntity<Order> updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        Order result =
                service.updateStatus(id, status);

        if (result == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(result);
    }

    // Update complete order
    @PutMapping("/{id}")
    public ResponseEntity<Order> updateOrder(
            @PathVariable Long id,
            @RequestBody Order updatedOrder) {

        Order result =
                service.updateOrder(id, updatedOrder);

        if (result == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(result);
    }

    // Delete order
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteOrder(
            @PathVariable Long id) {

        if (!service.deleteOrder(id)) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(
                "Order deleted successfully");
    }
}