package com.example.farmfresh;

public class OrderItem {
    private String name;
    private String quantity;
    private String price;
    private int image;

    public OrderItem(String name, String quantity, String price, int image) {
        this.name = name;
        this.quantity = quantity;
        this.price = price;
        this.image = image;
    }

    public String getName() {
        return name;
    }

    public String getQuantity() {
        return quantity;
    }

    public String getPrice() {
        return price;
    }

    public int getImage() {
        return image;
    }
}
