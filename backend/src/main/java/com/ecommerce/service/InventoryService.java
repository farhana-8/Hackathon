// This file manages the stock quantities for products.
package com.ecommerce.service;

import com.ecommerce.entity.Inventory;
import com.ecommerce.entity.User;
import com.ecommerce.repository.InventoryRepository;
import com.ecommerce.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InventoryService {

    private final InventoryRepository inventoryRepository;
    private final UserRepository userRepository;

    // This constructor receives the repositories needed by the inventory service.
    public InventoryService(InventoryRepository inventoryRepository, UserRepository userRepository) {
        this.inventoryRepository = inventoryRepository;
        this.userRepository = userRepository;
    }

    // Gets the full list of stock for all products
    public List<Inventory> getAllInventory() {
        return inventoryRepository.findAll();
    }

    // Updates the stock quantity for a specific product
    public Inventory updateStock(Long productId, Integer quantity, String userEmail) {
        Optional<Inventory> foundInventory = inventoryRepository.findById(productId);
        if (foundInventory.isEmpty()) {
            throw new RuntimeException("Stock record not found for this product id");
        }

        if (quantity < 0) {
            throw new RuntimeException("Stock cannot be negative");
        }

        User foundUser = findUserByEmail(userEmail);
        Inventory inventoryToUpdate = foundInventory.get();
        inventoryToUpdate.setQuantity(quantity);
        inventoryToUpdate.setUpdatedBy(foundUser.getId());
        return inventoryRepository.save(inventoryToUpdate);
    }

    // This method gets the user row that matches the given email.
    private User findUserByEmail(String email) {
        Optional<User> foundUser = userRepository.findByEmail(email);

        if (foundUser.isEmpty()) {
            throw new RuntimeException("User not found");
        }

        return foundUser.get();
    }
}
