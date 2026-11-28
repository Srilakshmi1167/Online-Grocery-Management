package com.klu.springmvc.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.klu.springmvc.entity.Delivery;
import com.klu.springmvc.service.DeliveryService;

@RestController
@RequestMapping("/deliveries")
@CrossOrigin
public class DeliveryController {

    private final DeliveryService service;

    public DeliveryController(DeliveryService service) {
        this.service = service;
    }

    @PostMapping
    public Delivery createDelivery(@RequestBody Delivery delivery) {
        return service.createDelivery(delivery);
    }

    @GetMapping
    public List<Delivery> getAllDeliveries() {
        return service.getAllDeliveries();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Delivery> getDeliveryById(
            @PathVariable Long id) {

        return service.getDeliveryById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/user/{userId}")
    public List<Delivery> getDeliveriesByUser(
            @PathVariable Long userId) {

        return service.getDeliveriesByUser(userId);
    }

    @GetMapping("/order/{orderId}")
    public ResponseEntity<Delivery> getDeliveryByOrder(
            @PathVariable Long orderId) {

        Delivery delivery = service.getDeliveryByOrder(orderId);

        if (delivery == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(delivery);
    }

    @GetMapping("/status/{status}")
    public List<Delivery> getDeliveriesByStatus(
            @PathVariable String status) {

        return service.getDeliveriesByStatus(status);
    }

    @PutMapping("/{id}/assign")
    public ResponseEntity<Delivery> assignDeliveryPerson(
            @PathVariable Long id,
            @RequestParam String deliveryPerson) {

        Delivery result =
                service.assignDeliveryPerson(id, deliveryPerson);

        if (result == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(result);
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<Delivery> updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        Delivery result = service.updateStatus(id, status);

        if (result == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(result);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteDelivery(
            @PathVariable Long id) {

        if (!service.deleteDelivery(id)) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok("Delivery deleted successfully");
    }
}