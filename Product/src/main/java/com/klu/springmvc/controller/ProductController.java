package com.klu.springmvc.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.klu.springmvc.entity.Product;
import com.klu.springmvc.service.ProductService;

@RestController
@RequestMapping("/products")
@CrossOrigin
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // Create product
    @PostMapping
    public Product createProduct(
            @RequestBody Product product) {

        return service.createProduct(product);
    }

    // Get all products
    @GetMapping
    public List<Product> getAllProducts() {

        return service.getAllProducts();
    }

    // Get product by ID
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(
            @PathVariable Long id) {

        return service.getProductById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Search by name
    @GetMapping("/search")
    public List<Product> searchByName(
            @RequestParam String name) {

        return service.searchByName(name);
    }

    // Get by category
    @GetMapping("/category/{category}")
    public List<Product> getByCategory(
            @PathVariable String category) {

        return service.getByCategory(category);
    }

    // Get products by maximum price
    @GetMapping("/price/{price}")
    public List<Product> getByPrice(
            @PathVariable Double price) {

        return service.getByPrice(price);
    }

    // Check availability
    @GetMapping("/{id}/available")
    public ResponseEntity<String> checkAvailability(
            @PathVariable Long id) {

        if (service.getProductById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        boolean available =
                service.isAvailable(id);

        if (available) {
            return ResponseEntity.ok(
                    "Product is available");
        }

        return ResponseEntity.ok(
                "Product is out of stock");
    }

    // Update product
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(
            @PathVariable Long id,
            @RequestBody Product updatedProduct) {

        Product result =
                service.updateProduct(
                        id, updatedProduct);

        if (result == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(result);
    }

    // Update quantity
    @PutMapping("/{id}/quantity")
    public ResponseEntity<Product> updateQuantity(
            @PathVariable Long id,
            @RequestParam Integer quantity) {

        Product result =
                service.updateQuantity(
                        id, quantity);

        if (result == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(result);
    }

    // Delete product
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(
            @PathVariable Long id) {

        if (!service.deleteProduct(id)) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(
                "Product deleted successfully");
    }
}