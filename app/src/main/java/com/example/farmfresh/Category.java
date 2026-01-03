package com.example.farmfresh;

public class Category {

    private String name;
    private int image;
    private String count;

    public Category(String name, int image, String count) {
        this.name = name;
        this.image = image;
        this.count = count;
    }

    public String getName() {
        return name;
    }

    public int getImage() {
        return image;
    }

    public String getCount() {
        return count;
    }
}
