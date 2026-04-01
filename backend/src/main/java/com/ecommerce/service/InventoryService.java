// This file manages the stock quantities for products.
package com.ecommerce.service;

import com.ecommerce.entity.Inventory;
import com.ecommerce.repository.InventoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventoryService {

    private final InventoryRepository inventoryRepository;
    // This constructor receives the repositories needed by the inventory service.
    public InventoryService(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    // Gets the full list of stock for all products
    public List<Inventory> getAllInventory() {
        return inventoryRepository.findAll();
    }
}
