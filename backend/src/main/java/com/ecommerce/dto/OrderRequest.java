// This file holds the request data for creating an order.
package com.ecommerce.dto;

import java.util.List;

public class OrderRequest {
    
    private Long userId;
    private String shippingAddress;
    private List<OrderItemRequest> items;

    // Gets the user making the order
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

    // Gets the list of items being ordered
    public List<OrderItemRequest> getItems() {
        return items;
    }

    // Sets the items being ordered
    public void setItems(List<OrderItemRequest> items) {
        this.items = items;
    }
}
