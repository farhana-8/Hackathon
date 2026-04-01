// This file serves inventory HTTP requests from the inventory service.
package com.ecommerce.controller;

import com.ecommerce.entity.Inventory;
import com.ecommerce.service.InventoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    // Requests all inventory details over HTTP
    @GetMapping
    public ResponseEntity<List<Inventory>> getInventory() {
        List<Inventory> list = inventoryService.getAllInventory();
        return ResponseEntity.ok(list);
    }

    // Updates a specific product's inventory over HTTP
    @PutMapping("/{productId}")
    public ResponseEntity<Inventory> updateStock(@PathVariable Long productId, @RequestParam Integer quantity, Authentication authentication) {
        Inventory updatedInventory = inventoryService.updateStock(productId, quantity, authentication.getName());
        return ResponseEntity.ok(updatedInventory);
    }
}
