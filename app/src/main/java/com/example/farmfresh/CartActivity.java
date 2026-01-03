package com.example.farmfresh;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.farmfresh.model.Cart;
import com.example.farmfresh.model.CartAdapter;
import com.example.farmfresh.model.ProductModel;
import com.google.android.material.card.MaterialCardView;

import java.util.List;

public class CartActivity extends AppCompatActivity implements CartAdapter.CartInteractionListener {

    private RecyclerView cartRecyclerView;
    private CartAdapter cartAdapter;
    private List<ProductModel> cartItems;
    private TextView subtotalPrice, deliveryFee, totalPrice;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationOnClickListener(v -> onBackPressed());

        cartRecyclerView = findViewById(R.id.cart_recycler_view);
        subtotalPrice = findViewById(R.id.subtotal_price);
        deliveryFee = findViewById(R.id.delivery_fee);
        totalPrice = findViewById(R.id.total_price);

        cartItems = Cart.getCartItems();
        cartAdapter = new CartAdapter(this, cartItems, this);

        cartRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        cartRecyclerView.setAdapter(cartAdapter);

        updateBillSummary();

        MaterialCardView applyCouponCard = findViewById(R.id.apply_coupon_card);
        applyCouponCard.setOnClickListener(v -> {
            Intent intent = new Intent(CartActivity.this, ApplyCouponActivity.class);
            startActivity(intent);
        });

        findViewById(R.id.checkout_button).setOnClickListener(v -> {
            Intent intent = new Intent(CartActivity.this, SelectDeliverySlotActivity.class);
            startActivity(intent);
        });
    }

    private void updateBillSummary() {
        double subtotal = 0;
        for (ProductModel item : cartItems) {
            subtotal += Double.parseDouble(item.getPrice()) * Integer.parseInt(item.getQuantity());
        }

        double delivery = 30; // Example delivery fee
        double total = subtotal + delivery;

        subtotalPrice.setText("₹" + String.format("%.2f", subtotal));
        deliveryFee.setText("₹" + String.format("%.2f", delivery));
        totalPrice.setText("₹" + String.format("%.2f", total));
    }

    @Override
    public void onQuantityChanged() {
        updateBillSummary();
    }

    @Override
    public void onItemRemoved(ProductModel product) {
        cartItems.remove(product);
        cartAdapter.notifyDataSetChanged();
        updateBillSummary();
        Toast.makeText(this, product.getName() + " removed from cart", Toast.LENGTH_SHORT).show();
    }
}
