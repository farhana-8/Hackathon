// This file represents the products table in the database.
package com.ecommerce.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
    private Double price;
    
    private Long brandId;
    private String category; // Electronics, Fashion, Stationery
    private Long sellerId; // References User ID mapped as SELLER_ADMIN
    private Boolean isActive;
    private String imageUrl; // URL to the product image

    @jakarta.persistence.Transient
    private Integer stock; // Loaded dynamically from inventory table

    // Default constructor for JPA
    public Product() {
    }

    // Gets the product ID
    public Long getId() {
        return id;
    }

    // Sets the product ID
    public void setId(Long id) {
        this.id = id;
    }

    // Gets the product name
    public String getName() {
        return name;
    }

    // Sets the product name
    public void setName(String name) {
        this.name = name;
    }

    // Gets the description
    public String getDescription() {
        return description;
    }

    // Sets the description
    public void setDescription(String description) {
        this.description = description;
    }

    // Gets the price
    public Double getPrice() {
        return price;
    }

    // Sets the price
    public void setPrice(Double price) {
        this.price = price;
    }

    // Gets the brand ID
    public Long getBrandId() {
        return brandId;
    }

    // Sets the brand ID
    public void setBrandId(Long brandId) {
        this.brandId = brandId;
    }

    // Gets the category
    public String getCategory() {
        return category;
    }

    // Sets the category
    public void setCategory(String category) {
        this.category = category;
    }

    // Gets the seller ID
    public Long getSellerId() {
        return sellerId;
    }

    // Sets the seller ID
    public void setSellerId(Long sellerId) {
        this.sellerId = sellerId;
    }

    // Checks if the product is active
    public Boolean getIsActive() {
        return isActive;
    }

    // Sets the active status
    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }

    // Gets the image URL
    public String getImageUrl() {
        return imageUrl;
    }

    // Sets the image URL
    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    // Gets the stock
    public Integer getStock() {
        return stock;
    }

    // Sets the stock
    public void setStock(Integer stock) {
        this.stock = stock;
    }
}
