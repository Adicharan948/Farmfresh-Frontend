package com.example.farmfresh;

public class FavoriteProduct {
    private String name;
    private String farmName;
    private double rating;
    private String stockStatus;
    private String price;
    private int image;

    public FavoriteProduct(String name, String farmName, double rating, String stockStatus, String price, int image) {
        this.name = name;
        this.farmName = farmName;
        this.rating = rating;
        this.stockStatus = stockStatus;
        this.price = price;
        this.image = image;
    }

    public String getName() {
        return name;
    }

    public String getFarmName() {
        return farmName;
    }

    public double getRating() {
        return rating;
    }

    public String getStockStatus() {
        return stockStatus;
    }

    public String getPrice() {
        return price;
    }

    public int getImage() {
        return image;
    }
}
