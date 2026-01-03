package com.example.farmfresh.model;

public class ProductInventory {
    private int id;
    private String name;
    private String price;
    private int stock;
    private String imageUrl;

    public ProductInventory(int id, String name, String price, int stock, String imageUrl) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.imageUrl = imageUrl;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public String getImageUrl() {
        return imageUrl;
    }
}
