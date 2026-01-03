package com.example.farmfresh.model;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.annotations.SerializedName;

public class ProductModel implements Parcelable {

    @SerializedName("id")
    private int id;

    @SerializedName("name")
    private String name;

    @SerializedName("price")
    private String price;

    @SerializedName("unit")
    private String unit;

    @SerializedName("quantity")
    private String quantity;

    @SerializedName("description")
    private String description;

    @SerializedName("image_url")
    private String imageUrl;

    protected ProductModel(Parcel in) {
        id = in.readInt();
        name = in.readString();
        price = in.readString();
        unit = in.readString();
        quantity = in.readString();
        description = in.readString();
        imageUrl = in.readString();
    }

    public static final Creator<ProductModel> CREATOR = new Creator<ProductModel>() {
        @Override
        public ProductModel createFromParcel(Parcel in) {
            return new ProductModel(in);
        }

        @Override
        public ProductModel[] newArray(int size) {
            return new ProductModel[size];
        }
    };

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(id);
        dest.writeString(name);
        dest.writeString(price);
        dest.writeString(unit);
        dest.writeString(quantity);
        dest.writeString(description);
        dest.writeString(imageUrl);
    }

    /* ================= GETTERS ================= */

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPrice() {
        return price;
    }

    public String getUnit() {
        return unit;
    }

    public String getQuantity() {
        return quantity;
    }

    public String getDescription() {
        return description;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    /* ================= SETTERS ================= */

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }

    /* ================= HELPER METHODS ================= */

    // ✅ SAFE PRICE DISPLAY FOR UI
    public String getPriceText() {
        return "₹" + price + " / " + unit;
    }
}
