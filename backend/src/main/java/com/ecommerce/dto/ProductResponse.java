// This file defines the product data returned to the frontend.
package com.ecommerce.dto;

public class ProductResponse {

    private Long id;
    private String name;
    private String description;
    private Double price;
    private String category;
    private Long sellerId;
    private String sellerName;
    private String sellerEmail;
    private String sellerPhone;
    private Boolean isActive;
    private String imageUrl;
    private Integer stock;

    // Default constructor for sending product response data.
    public ProductResponse() {
    }

    // Gets the product id.
    public Long getId() {
        return id;
    }

    // Sets the product id.
    public void setId(Long id) {
        this.id = id;
    }

    // Gets the product name.
    public String getName() {
        return name;
    }

    // Sets the product name.
    public void setName(String name) {
        this.name = name;
    }

    // Gets the product description.
    public String getDescription() {
        return description;
    }

    // Sets the product description.
    public void setDescription(String description) {
        this.description = description;
    }

    // Gets the product price.
    public Double getPrice() {
        return price;
    }

    // Sets the product price.
    public void setPrice(Double price) {
        this.price = price;
    }

    // Gets the product category.
    public String getCategory() {
        return category;
    }

    // Sets the product category.
    public void setCategory(String category) {
        this.category = category;
    }

    // Gets the seller id.
    public Long getSellerId() {
        return sellerId;
    }

    // Sets the seller id.
    public void setSellerId(Long sellerId) {
        this.sellerId = sellerId;
    }

    // Gets the seller name.
    public String getSellerName() {
        return sellerName;
    }

    // Sets the seller name.
    public void setSellerName(String sellerName) {
        this.sellerName = sellerName;
    }

    // Gets the seller email.
    public String getSellerEmail() {
        return sellerEmail;
    }

    // Sets the seller email.
    public void setSellerEmail(String sellerEmail) {
        this.sellerEmail = sellerEmail;
    }

    // Gets the seller phone.
    public String getSellerPhone() {
        return sellerPhone;
    }

    // Sets the seller phone.
    public void setSellerPhone(String sellerPhone) {
        this.sellerPhone = sellerPhone;
    }

    // Gets the product active flag.
    public Boolean getIsActive() {
        return isActive;
    }

    // Sets the product active flag.
    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }

    // Gets the image url.
    public String getImageUrl() {
        return imageUrl;
    }

    // Sets the image url.
    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    // Gets the current stock.
    public Integer getStock() {
        return stock;
    }

    // Sets the current stock.
    public void setStock(Integer stock) {
        this.stock = stock;
    }
}
