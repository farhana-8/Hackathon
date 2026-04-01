package com.ecommerce.dto;

public class ProfileUpdateRequest {
    private String name;
    private String phone;
    private String address;

    // Gets the name
    public String getName() {
        return name;
    }

    // Sets the name
    public void setName(String name) {
        this.name = name;
    }

    // Gets the phone
    public String getPhone() {
        return phone;
    }

    // Sets the phone
    public void setPhone(String phone) {
        this.phone = phone;
    }

    // Gets the address
    public String getAddress() {
        return address;
    }

    // Sets the address
    public void setAddress(String address) {
        this.address = address;
    }
}
