// This file defines the structure for receiving login or registration details from the user.
package com.ecommerce.dto;

public class AuthRequest {
    
    private String name;
    private String email;
    private String password;
    private String phone;

    // Gets the user name
    public String getName() {
        return name;
    }

    // Sets the user name
    public void setName(String name) {
        this.name = name;
    }

    // Gets the email address
    public String getEmail() {
        return email;
    }

    // Sets the email address
    public void setEmail(String email) {
        this.email = email;
    }

    // Gets the raw password
    public String getPassword() {
        return password;
    }

    // Sets the raw password
    public void setPassword(String password) {
        this.password = password;
    }

    // Gets the phone number
    public String getPhone() {
        return phone;
    }

    // Sets the phone number
    public void setPhone(String phone) {
        this.phone = phone;
    }
}
