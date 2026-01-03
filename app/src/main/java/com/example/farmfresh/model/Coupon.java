package com.example.farmfresh.model;

public class Coupon {
    private String code;
    private String description;
    private String saveAmount;

    public Coupon(String code, String description, String saveAmount) {
        this.code = code;
        this.description = description;
        this.saveAmount = saveAmount;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public String getSaveAmount() {
        return saveAmount;
    }
}
