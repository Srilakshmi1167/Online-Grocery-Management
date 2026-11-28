package com.klu.Inventory.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.klu.Inventory.Repository.InventoryRepository;
import com.klu.Inventory.entity.Inventory;

@Service
public class InventoryService {

    private final InventoryRepository repository;

    public InventoryService(InventoryRepository repository) {
        this.repository = repository;
    }

    // Add inventory
    public Inventory addInventory(Inventory inventory) {

        if (inventory.getQuantity() < 0) {
            throw new IllegalArgumentException(
                    "Quantity cannot be negative");
        }

        if (inventory.getReorderLevel() < 0) {
            throw new IllegalArgumentException(
                    "Reorder level cannot be negative");
        }

        return repository.save(inventory);
    }

    // Get all inventory
    public List<Inventory> getAllInventory() {

        return repository.findAll();
    }

    // Get inventory by ID
    public Optional<Inventory> getInventoryById(Long id) {

        return repository.findById(id);
    }

    // Get inventory by Product ID
    public Optional<Inventory> getByProductId(Long productId) {

        return repository.findByProductId(productId);
    }

    // Update inventory
    public Inventory updateInventory(
            Long id,
            Inventory updatedInventory) {

        Optional<Inventory> optionalInventory =
                repository.findById(id);

        if (optionalInventory.isEmpty()) {
            return null;
        }

        if (updatedInventory.getQuantity() < 0) {
            throw new IllegalArgumentException(
                    "Quantity cannot be negative");
        }

        if (updatedInventory.getReorderLevel() < 0) {
            throw new IllegalArgumentException(
                    "Reorder level cannot be negative");
        }

        Inventory inventory = optionalInventory.get();

        inventory.setProductId(
                updatedInventory.getProductId());

        inventory.setQuantity(
                updatedInventory.getQuantity());

        inventory.setReorderLevel(
                updatedInventory.getReorderLevel());

        return repository.save(inventory);
    }

    // Delete inventory
    public boolean deleteInventory(Long id) {

        if (!repository.existsById(id)) {
            return false;
        }

        repository.deleteById(id);

        return true;
    }

    // Check stock availability
    public boolean isAvailable(
            Long productId,
            int quantity) {

        if (quantity <= 0) {
            return false;
        }

        Optional<Inventory> optionalInventory =
                repository.findByProductId(productId);

        if (optionalInventory.isEmpty()) {
            return false;
        }

        Inventory inventory = optionalInventory.get();

        return inventory.getQuantity() >= quantity;
    }

    // Reduce stock after order
    public boolean reduceStock(
            Long productId,
            int quantity) {

        if (quantity <= 0) {
            return false;
        }

        Optional<Inventory> optionalInventory =
                repository.findByProductId(productId);

        if (optionalInventory.isEmpty()) {
            return false;
        }

        Inventory inventory = optionalInventory.get();

        if (inventory.getQuantity() < quantity) {
            return false;
        }

        inventory.setQuantity(
                inventory.getQuantity() - quantity);

        repository.save(inventory);

        return true;
    }

    // Check low stock
    public boolean isLowStock(Long productId) {

        Optional<Inventory> optionalInventory =
                repository.findByProductId(productId);

        if (optionalInventory.isEmpty()) {
            return false;
        }

        Inventory inventory = optionalInventory.get();

        return inventory.getQuantity()
                <= inventory.getReorderLevel();
    }
}