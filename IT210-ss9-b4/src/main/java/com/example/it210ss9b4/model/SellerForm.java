package com.example.it210ss9b4.model;


public class SellerForm {

    // Bước 1
    private String fullName;
    private String email;

    // Bước 2
    private String shopName;
    private String description;

    // getter/setter
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getShopName() { return shopName; }
    public void setShopName(String shopName) { this.shopName = shopName; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}