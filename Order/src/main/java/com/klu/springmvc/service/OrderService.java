package com.klu.springmvc.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.klu.springmvc.entity.Order;
import com.klu.springmvc.repository.OrderRepository;

@Service
public class OrderService {

    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    // Create order
    public Order createOrder(Order order) {

        if (order.getStatus() == null ||
                order.getStatus().isEmpty()) {

            order.setStatus("PLACED");
        }

        return repository.save(order);
    }

    // Get all orders
    public List<Order> getAllOrders() {

        return repository.findAll();
    }

    // Get order by ID
    public Optional<Order> getOrderById(Long id) {

        return repository.findById(id);
    }

    // Get orders by user
    public List<Order> getOrdersByUser(Long userId) {

        return repository.findByUserId(userId);
    }

    // Get orders by product
    public List<Order> getOrdersByProduct(Long productId) {

        return repository.findByProductId(productId);
    }

    // Get orders by status
    public List<Order> getOrdersByStatus(String status) {

        return repository.findByStatus(status);
    }

    // Update order status
    public Order updateStatus(Long id, String status) {

        Optional<Order> optional =
                repository.findById(id);

        if (optional.isEmpty()) {
            return null;
        }

        Order order = optional.get();

        order.setStatus(status);

        return repository.save(order);
    }

    // Update order
    public Order updateOrder(Long id, Order updatedOrder) {

        Optional<Order> optional =
                repository.findById(id);

        if (optional.isEmpty()) {
            return null;
        }

        Order order = optional.get();

        order.setUserId(updatedOrder.getUserId());
        order.setProductId(updatedOrder.getProductId());
        order.setQuantity(updatedOrder.getQuantity());
        order.setTotalAmount(updatedOrder.getTotalAmount());
        order.setStatus(updatedOrder.getStatus());
        order.setAddress(updatedOrder.getAddress());

        return repository.save(order);
    }

    // Delete order
    public boolean deleteOrder(Long id) {

        if (!repository.existsById(id)) {
            return false;
        }

        repository.deleteById(id);

        return true;
    }
}