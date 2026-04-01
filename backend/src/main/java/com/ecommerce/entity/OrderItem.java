// This file represents the order_items table tracking individual products per order.
package com.ecommerce.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "order_items")
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long orderId;
    private Long productId;
    private Integer quantity;
    private Double price;

    // Default constructor for JPA
    public OrderItem() {
    }

    // Gets the order item ID
    public Long getId() {
        return id;
    }

    // Sets the order item ID
    public void setId(Long id) {
        this.id = id;
    }

    // Gets the associated order block ID
    public Long getOrderId() {
        return orderId;
    }

    // Sets the associated order ID
    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    // Gets the product ID
    public Long getProductId() {
        return productId;
    }

    // Sets the product ID for this item entry
    public void setProductId(Long productId) {
        this.productId = productId;
    }

    // Gets the quantity of this item
    public Integer getQuantity() {
        return quantity;
    }

    // Sets the quantity
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    // Gets the individual price of the product
    public Double getPrice() {
        return price;
    }

    // Sets the individual price
    public void setPrice(Double price) {
        this.price = price;
    }
}
