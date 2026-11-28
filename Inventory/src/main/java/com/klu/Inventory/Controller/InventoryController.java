package com.klu.Inventory.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.klu.Inventory.entity.Inventory;
import com.klu.Inventory.Service.InventoryService;

@RestController
@RequestMapping("/inventory")
@CrossOrigin
public class InventoryController {

    private final InventoryService service;

    public InventoryController(InventoryService service) {
        this.service = service;
    }

    // Add inventory
    @PostMapping
    public Inventory addInventory(@RequestBody Inventory inventory) {
        return service.addInventory(inventory);
    }

    // Get all inventory
    @GetMapping
    public List<Inventory> getAllInventory() {
        return service.getAllInventory();
    }

    // Get inventory by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getInventoryById(@PathVariable Long id) {

        return service.getInventoryById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Get inventory by Product ID
    @GetMapping("/product/{productId}")
    public ResponseEntity<?> getByProductId(@PathVariable Long productId) {

        return service.getByProductId(productId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Update inventory
    @PutMapping("/{id}")
    public ResponseEntity<?> updateInventory(
            @PathVariable Long id,
            @RequestBody Inventory inventory) {

        Inventory result = service.updateInventory(id, inventory);

        if (result == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(result);
    }

    // Delete inventory
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteInventory(@PathVariable Long id) {

        if (!service.deleteInventory(id)) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok("Inventory deleted successfully");
    }

    // Check stock availability
    @GetMapping("/availability/{productId}")
    public boolean checkAvailability(
            @PathVariable Long productId,
            @RequestParam int quantity) {

        return service.isAvailable(productId, quantity);
    }

    // Reduce stock after order
    @PutMapping("/reduce/{productId}")
    public ResponseEntity<?> reduceStock(
            @PathVariable Long productId,
            @RequestParam int quantity) {

        boolean result = service.reduceStock(productId, quantity);

        if (!result) {
            return ResponseEntity.badRequest()
                    .body("Insufficient stock or product not found");
        }

        return ResponseEntity.ok("Stock reduced successfully");
    }

    // Check low stock
    @GetMapping("/low-stock/{productId}")
    public boolean checkLowStock(@PathVariable Long productId) {
        return service.isLowStock(productId);
    }
}