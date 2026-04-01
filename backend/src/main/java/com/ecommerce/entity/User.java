// This file represents the users table in the database.
package com.ecommerce.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String password;
    private String role; // CUSTOMER, SELLER_ADMIN, INVENTORY_ADMIN
    private String phone;
    private String address;
    private LocalDateTime createdAt;

    // Default constructor is required by JPA
    public User() {
    }

    // Gets the user ID
    public Long getId() {
        return id;
    }

    // Sets the user ID
    public void setId(Long id) {
        this.id = id;
    }

    // Gets the user name
    public String getName() {
        return name;
    }

    // Sets the user name
    public void setName(String name) {
        this.name = name;
    }

    // Gets the user email
    public String getEmail() {
        return email;
    }

    // Sets the user email
    public void setEmail(String email) {
        this.email = email;
    }

    // Gets the user password
    public String getPassword() {
        return password;
    }

    // Sets the user password
    public void setPassword(String password) {
        this.password = password;
    }

    // Gets the user role
    public String getRole() {
        return role;
    }

    // Sets the user role
    public void setRole(String role) {
        this.role = role;
    }

    // Gets the user phone
    public String getPhone() {
        return phone;
    }

    // Sets the user phone
    public void setPhone(String phone) {
        this.phone = phone;
    }

    // Gets the user address
    public String getAddress() {
        return address;
    }

    // Sets the user address
    public void setAddress(String address) {
        this.address = address;
    }

    // Gets the creation time
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    // Sets the creation time
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
