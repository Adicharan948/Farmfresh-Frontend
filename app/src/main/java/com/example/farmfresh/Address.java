package com.example.farmfresh;

public class Address {
    private String type;
    private String name;
    private String address;
    private String phone;
    private boolean isDefault;

    public Address(String type, String name, String address, String phone, boolean isDefault) {
        this.type = type;
        this.name = name;
        this.address = address;
        this.phone = phone;
        this.isDefault = isDefault;
    }

    public String getType() {
        return type;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public String getPhone() {
        return phone;
    }

    public boolean isDefault() {
        return isDefault;
    }

    public void setDefault(boolean aDefault) {
        isDefault = aDefault;
    }
}
