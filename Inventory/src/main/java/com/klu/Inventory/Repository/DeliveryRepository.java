package com.klu.Inventory.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.klu.Inventory.entity.Delivery;

public interface DeliveryRepository extends JpaRepository<Delivery, Long> {

    List<Delivery> findByUserId(Long userId);

    Delivery findByOrderId(Long orderId);

    List<Delivery> findByStatus(String status);
}