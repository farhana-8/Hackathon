// This file represents the inventory table tracking product stock amounts.
package com.ecommerce.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "inventory")
public class Inventory {

    @Id
    private Long productId;

    private Integer quantity;
    private Long updatedBy; // References the INVENTORY_ADMIN user ID

    // Default constructor for JPA
    public Inventory() {
    }

    // Gets the product ID mapping to stock
    public Long getProductId() {
        return productId;
    }

    // Sets the product ID
    public void setProductId(Long productId) {
        this.productId = productId;
    }

    // Gets the current stock quantity
    public Integer getQuantity() {
        return quantity;
    }

    // Sets the current stock quantity
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    // Gets the user who last changed this stock
    public Long getUpdatedBy() {
        return updatedBy;
    }

    // Sets the user ID of the updater
    public void setUpdatedBy(Long updatedBy) {
        this.updatedBy = updatedBy;
    }
}
