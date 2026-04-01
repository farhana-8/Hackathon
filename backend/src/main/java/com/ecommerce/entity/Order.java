// This file represents the orders table containing total price and status.
package com.ecommerce.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private String shippingAddress;
    private Double totalPrice;
    private String status; // PENDING, CONFIRMED, SHIPPED, DELIVERED, CANCELLED
    private LocalDateTime createdAt;

    // Default constructor for JPA
    public Order() {
    }

    // Gets the order ID
    public Long getId() {
        return id;
    }

    // Sets the order ID
    public void setId(Long id) {
        this.id = id;
    }

    // Gets the user ID who placed the order
    public Long getUserId() {
        return userId;
    }

    // Sets the user ID
    public void setUserId(Long userId) {
        this.userId = userId;
    }

    // Gets the shipping address
    public String getShippingAddress() {
        return shippingAddress;
    }

    // Sets the shipping address
    public void setShippingAddress(String shippingAddress) {
        this.shippingAddress = shippingAddress;
    }

    // Gets the final price
    public Double getTotalPrice() {
        return totalPrice;
    }

    // Sets the total price
    public void setTotalPrice(Double totalPrice) {
        this.totalPrice = totalPrice;
    }

    // Gets the current status
    public String getStatus() {
        return status;
    }

    // Sets the current status
    public void setStatus(String status) {
        this.status = status;
    }

    // Gets when the order was created
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    // Sets when the order was created
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
