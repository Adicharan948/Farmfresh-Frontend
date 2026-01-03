package com.example.farmfresh;

public class ProductCategory {
    private String name;
    private String productCount;
    private int image;

    public ProductCategory(String name, String productCount, int image) {
        this.name = name;
        this.productCount = productCount;
        this.image = image;
    }

    public String getName() {
        return name;
    }

    public String getProductCount() {
        return productCount;
    }

    public int getImage() {
        return image;
    }
}
