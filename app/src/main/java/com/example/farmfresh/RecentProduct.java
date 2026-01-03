package com.example.farmfresh;

public class RecentProduct {

    private String name;
    private String price;
    private String stock;
    private String imageUrl;

    public RecentProduct(String name, String price, String stock, String imageUrl) {
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.imageUrl = imageUrl;
    }

    public String getName() {
        return name;
    }

    public String getPrice() {
        return price;
    }

    public String getStock() {
        return stock;
    }

    public String getImageUrl() {
        return imageUrl;
    }
}
