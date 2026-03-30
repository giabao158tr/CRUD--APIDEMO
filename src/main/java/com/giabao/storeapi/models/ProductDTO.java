package com.giabao.storeapi.models;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public class ProductDTO {
    @NotEmpty(message = "The name is required")
    private String name;
    
    @NotEmpty(message = "The brand is required")
    private String brand;
    
    @NotEmpty(message = "The category is required")
    private String category;
    
    @Min(0)
    private double price;
    
    @NotEmpty(message = "The description is required")
    @Size(min = 10, max = 2000, message = "The description must be between 10 and 2000 characters")
    private String description;
    
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getBrand() {
        return brand;
    }
    public void setBrand(String brand) {
        this.brand = brand;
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
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
}