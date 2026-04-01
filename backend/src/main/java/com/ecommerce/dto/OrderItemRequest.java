// This file represents a single item inside an OrderRequest.
package com.ecommerce.dto;

public class OrderItemRequest {
    
    private Long productId;
    private Integer quantity;

    // Gets the product ID being bought
    public Long getProductId() {
        return productId;
    }

    // Sets the product ID
    public void setProductId(Long productId) {
        this.productId = productId;
    }

    // Gets how many items are being bought
    public Integer getQuantity() {
        return quantity;
    }

    // Sets the quantity
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}
