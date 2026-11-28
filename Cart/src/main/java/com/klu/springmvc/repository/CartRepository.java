package com.klu.springmvc.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.klu.springmvc.entity.*;

@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {

    Cart findByUserIdAndProductId(Long userId, Long productId);

    List<Cart> findByUserId(Long userId);
}