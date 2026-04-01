// This file defines the structure for sending a JWT token back to the user after login.
package com.ecommerce.dto;

public class AuthResponse {
    
    private String token;
    private String role;
    private Long id;
    private String name;
    private String email;
    private String phone;
    private String address;

    // Default constructor for sending auth response data.
    public AuthResponse() {
    }

    // Constructor to easily create a response
    public AuthResponse(String token, String role, Long id, String name, String email, String phone, String address) {
        this.token = token;
        this.role = role;
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
    }

    // Gets the JWT token
    public String getToken() {
        return token;
    }

    // Sets the JWT token
    public void setToken(String token) {
        this.token = token;
    }

    // Gets the user role
    public String getRole() {
        return role;
    }

    // Sets the user role
    public void setRole(String role) {
        this.role = role;
    }

    // Gets the user id.
    public Long getId() {
        return id;
    }

    // Sets the user id.
    public void setId(Long id) {
        this.id = id;
    }

    // Gets the user name.
    public String getName() {
        return name;
    }

    // Sets the user name.
    public void setName(String name) {
        this.name = name;
    }

    // Gets the user email.
    public String getEmail() {
        return email;
    }

    // Sets the user email.
    public void setEmail(String email) {
        this.email = email;
    }

    // Gets the user phone.
    public String getPhone() {
        return phone;
    }

    // Sets the user phone.
    public void setPhone(String phone) {
        this.phone = phone;
    }

    // Gets the user address.
    public String getAddress() {
        return address;
    }

    // Sets the user address.
    public void setAddress(String address) {
        this.address = address;
    }
}
