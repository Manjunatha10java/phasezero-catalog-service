package com.org.phasezero_catalog_service.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity

public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;   // Internal DB primary key
    private String partNumber;   // Business key
    private String partName;
    private String category;
    private double price;
    private int stock;
    private Instant createdAt;
    public Product() {}
    public Product(String partNumber, String partName, String category, double price, int stock) {
        this.partNumber = partNumber;
        this.partName = partName;
        this.category = category;
        this.price = price;
        this.stock = stock;
    }


    // ---------------- GETTERS & SETTERS ----------------

    public Long getId() {
        return id;
    }

    public String getPartNumber() {
        return partNumber;
    }

    public void setPartNumber(String partNumber) {
        this.partNumber = partNumber;
    }

    public String getPartName() {
        return partName;
    }

    public void setPartName(String partName) {
        this.partName = partName.toLowerCase(); // normalize on setter too
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
