package com.example.farmfresh.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class ProductResponse {

    @SerializedName("success")
    private boolean success;

    // ✅ For CREATE PRODUCT
    @SerializedName("product_id")
    private int product_id;

    // ✅ For GET PRODUCTS
    @SerializedName("products")
    private List<ProductModel> products;

    @SerializedName("message")
    private String message;

    /* ================= GETTERS ================= */

    public boolean isSuccess() {
        return success;
    }

    public int getProductId() {
        return product_id;
    }

    public List<ProductModel> getProducts() {
        return products;
    }

    public String getMessage() {
        return message;
    }

    /* ================= OPTIONAL SETTERS ================= */

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public void setProductId(int product_id) {
        this.product_id = product_id;
    }

    public void setProducts(List<ProductModel> products) {
        this.products = products;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
