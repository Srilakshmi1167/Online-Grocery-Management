package com.klu.springmvc.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.klu.springmvc.entity.Product;
import com.klu.springmvc.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    // Create product
    public Product createProduct(Product product) {

        return repository.save(product);
    }

    // Get all products
    public List<Product> getAllProducts() {

        return repository.findAll();
    }

    // Get product by ID
    public Optional<Product> getProductById(Long id) {

        return repository.findById(id);
    }

    // Search product by name
    public List<Product> searchByName(String name) {

        return repository.findByNameContainingIgnoreCase(name);
    }

    // Get products by category
    public List<Product> getByCategory(String category) {

        return repository.findByCategoryIgnoreCase(category);
    }

    // Get products below or equal to price
    public List<Product> getByPrice(Double price) {

        return repository.findByPriceLessThanEqual(price);
    }

    // Check product availability
    public boolean isAvailable(Long id) {

        Optional<Product> optional =
                repository.findById(id);

        if (optional.isEmpty()) {
            return false;
        }

        Product product = optional.get();

        return product.getQuantity() != null
                && product.getQuantity() > 0;
    }

    // Update product
    public Product updateProduct(
            Long id,
            Product updatedProduct) {

        Optional<Product> optional =
                repository.findById(id);

        if (optional.isEmpty()) {
            return null;
        }

        Product product = optional.get();

        product.setName(updatedProduct.getName());
        product.setCategory(updatedProduct.getCategory());
        product.setPrice(updatedProduct.getPrice());
        product.setQuantity(updatedProduct.getQuantity());
        product.setDescription(updatedProduct.getDescription());
        product.setImageUrl(updatedProduct.getImageUrl());

        return repository.save(product);
    }

    // Update stock quantity
    public Product updateQuantity(
            Long id,
            Integer quantity) {

        Optional<Product> optional =
                repository.findById(id);

        if (optional.isEmpty()) {
            return null;
        }

        Product product = optional.get();

        product.setQuantity(quantity);

        return repository.save(product);
    }

    // Delete product
    public boolean deleteProduct(Long id) {

        if (!repository.existsById(id)) {
            return false;
        }

        repository.deleteById(id);

        return true;
    }
}