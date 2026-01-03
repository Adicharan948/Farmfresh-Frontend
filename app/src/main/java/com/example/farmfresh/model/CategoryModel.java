package com.example.farmfresh.model;

public class CategoryModel {

    String name;
    String count;
    int image;

    public CategoryModel(String name, String count, int image) {
        this.name = name;
        this.count = count;
        this.image = image;
    }

    public String getName() {
        return name;
    }

    public String getCount() {
        return count;
    }

    public int getImage() {
        return image;
    }
}

