package com.klu.springmvc.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.klu.springmvc.repository.*;
import com.klu.springmvc.entity.*;

@Service
public class CartService {

    private final CartRepository repository;

    public CartService(CartRepository repository) {
        this.repository = repository;
    }

    // Add product to cart
    public Cart addToCart(Cart cart) {

        Cart existingCart =
                repository.findByUserIdAndProductId(
                        cart.getUserId(),
                        cart.getProductId());

        if (existingCart != null) {

            existingCart.setQuantity(
                    existingCart.getQuantity() + cart.getQuantity());

            return repository.save(existingCart);
        }

        return repository.save(cart);
    }

    // Get all cart items
    public List<Cart> getAllCartItems() {
        return repository.findAll();
    }

    // Get customer's cart
    public List<Cart> getUserCart(Long userId) {
        return repository.findByUserId(userId);
    }

    // Get cart item by ID
    public Optional<Cart> getCartById(Long id) {
        return repository.findById(id);
    }

    // Update quantity
    public Cart updateQuantity(Long id, int quantity) {

        Optional<Cart> optionalCart = repository.findById(id);

        if (optionalCart.isEmpty()) {
            return null;
        }

        Cart cart = optionalCart.get();
        cart.setQuantity(quantity);

        return repository.save(cart);
    }

    // Remove product from cart
    public boolean removeFromCart(Long id) {

        if (!repository.existsById(id)) {
            return false;
        }

        repository.deleteById(id);

        return true;
    }

    // Clear customer's cart
    public void clearCart(Long userId) {

        List<Cart> cartItems = repository.findByUserId(userId);

        repository.deleteAll(cartItems);
    }
}