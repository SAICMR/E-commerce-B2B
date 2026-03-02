package com.example.shipping.model;

public class Product {
    private String id;
    private String name;
    private double price;
    private double weightKg; // in kg
    private String dimensions; // free text

    public Product() {}

    public Product(String id, String name, double price, double weightKg, String dimensions) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.weightKg = weightKg;
        this.dimensions = dimensions;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public double getWeightKg() { return weightKg; }
    public void setWeightKg(double weightKg) { this.weightKg = weightKg; }
    public String getDimensions() { return dimensions; }
    public void setDimensions(String dimensions) { this.dimensions = dimensions; }
}
