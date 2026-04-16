package com.ecommerce.db;

public class Product {
    private int id;
    private String name;
    private String category;
    private double price;
    private int salesCount;

    public Product(int id, String name, String category, double price, int salesCount) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.salesCount = salesCount;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }
    public int getSalesCount() { return salesCount; }
}