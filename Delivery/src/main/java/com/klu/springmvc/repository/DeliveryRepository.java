package com.klu.springmvc.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.klu.springmvc.entity.Delivery;

@Repository
public interface DeliveryRepository
        extends JpaRepository<Delivery, Long> {

    List<Delivery> findByUserId(Long userId);

    Delivery findByOrderId(Long orderId);

    List<Delivery> findByStatus(String status);
}