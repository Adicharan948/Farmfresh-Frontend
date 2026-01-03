package com.example.farmfresh.model;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    private static final List<ProductModel> cartItems = new ArrayList<>();

    public static void addProduct(ProductModel product, int quantity) {
        for (ProductModel cartItem : cartItems) {
            if (cartItem.getId() == product.getId()) {
                int currentQuantity = 0;
                try {
                    currentQuantity = Integer.parseInt(cartItem.getQuantity());
                } catch (NumberFormatException e) {
                    // In case the quantity is not a valid number
                }
                cartItem.setQuantity(String.valueOf(currentQuantity + quantity));
                return;
            }
        }
        product.setQuantity(String.valueOf(quantity));
        cartItems.add(product);
    }

    public static List<ProductModel> getCartItems() {
        return cartItems;
    }
}
