package com.klu.springmvc.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.klu.springmvc.entity.*;
import com.klu.springmvc.service.*;

@RestController
@RequestMapping("/cart")
@CrossOrigin
public class CartController {

    private final CartService service;

    public CartController(CartService service) {
        this.service = service;
    }

    // Add product to cart
    @PostMapping
    public Cart addToCart(@RequestBody Cart cart) {
        return service.addToCart(cart);
    }

    // Get all cart items
    @GetMapping
    public List<Cart> getAllCartItems() {
        return service.getAllCartItems();
    }

    // Get customer's cart
    @GetMapping("/user/{userId}")
    public List<Cart> getUserCart(@PathVariable Long userId) {
        return service.getUserCart(userId);
    }

    // Get cart item by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getCartById(@PathVariable Long id) {

        return service.getCartById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Update quantity
    @PutMapping("/{id}")
    public ResponseEntity<?> updateQuantity(
            @PathVariable Long id,
            @RequestParam int quantity) {

        Cart result = service.updateQuantity(id, quantity);

        if (result == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(result);
    }

    // Remove product from cart
    @DeleteMapping("/{id}")
    public ResponseEntity<?> removeFromCart(@PathVariable Long id) {

        if (!service.removeFromCart(id)) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok("Product removed from cart");
    }

    // Clear customer's cart
    @DeleteMapping("/user/{userId}")
    public ResponseEntity<?> clearCart(@PathVariable Long userId) {

        service.clearCart(userId);

        return ResponseEntity.ok("Cart cleared successfully");
    }
}