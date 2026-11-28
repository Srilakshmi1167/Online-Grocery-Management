package com.klu.springmvc.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.klu.springmvc.entity.Delivery;
import com.klu.springmvc.repository.DeliveryRepository;

@Service
public class DeliveryService {

    private final DeliveryRepository repository;

    public DeliveryService(DeliveryRepository repository) {
        this.repository = repository;
    }

    // Create delivery
    public Delivery createDelivery(Delivery delivery) {

        if (delivery.getStatus() == null ||
                delivery.getStatus().isEmpty()) {

            delivery.setStatus("PENDING");
        }

        return repository.save(delivery);
    }

    // Get all deliveries
    public List<Delivery> getAllDeliveries() {
        return repository.findAll();
    }

    // Get delivery by ID
    public Optional<Delivery> getDeliveryById(Long id) {
        return repository.findById(id);
    }

    // Get deliveries by user
    public List<Delivery> getDeliveriesByUser(Long userId) {
        return repository.findByUserId(userId);
    }

    // Get delivery by order
    public Delivery getDeliveryByOrder(Long orderId) {
        return repository.findByOrderId(orderId);
    }

    // Get deliveries by status
    public List<Delivery> getDeliveriesByStatus(String status) {
        return repository.findByStatus(status);
    }

    // Assign delivery person
    public Delivery assignDeliveryPerson(
            Long id,
            String deliveryPerson) {

        Optional<Delivery> optional =
                repository.findById(id);

        if (optional.isEmpty()) {
            return null;
        }

        Delivery delivery = optional.get();

        delivery.setDeliveryPerson(deliveryPerson);

        return repository.save(delivery);
    }

    // Update delivery status
    public Delivery updateStatus(
            Long id,
            String status) {

        Optional<Delivery> optional =
                repository.findById(id);

        if (optional.isEmpty()) {
            return null;
        }

        Delivery delivery = optional.get();

        delivery.setStatus(status);

        return repository.save(delivery);
    }

    // Delete delivery
    public boolean deleteDelivery(Long id) {

        if (!repository.existsById(id)) {
            return false;
        }

        repository.deleteById(id);

        return true;
    }
}