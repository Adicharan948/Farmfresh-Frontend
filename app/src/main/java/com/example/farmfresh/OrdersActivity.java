package com.example.farmfresh;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;

public class OrdersActivity extends AppCompatActivity implements OrderAdapter.OnOrderClickListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_orders);

        SharedPreferences prefs = getSharedPreferences("FarmFreshPrefs", MODE_PRIVATE);
        if (!prefs.contains("user_id")) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> getOnBackPressedDispatcher().onBackPressed());

        RecyclerView ordersRecyclerView = findViewById(R.id.orders_recycler_view);
        ordersRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        // TODO: Replace with actual data
        List<Order> orders = new ArrayList<>();
        orders.add(new Order("#1235", "Dec 16, 2024", "Rahul Verma", "5 Items", "₹ 450", "Pending"));
        orders.add(new Order("#1234", "Dec 15, 2024", "Priya Sharma", "3 Items", "₹ 210", "Pending"));
        orders.add(new Order("#1236", "Dec 14, 2024", "Amit Patel", "4 Items", "₹ 320", "Confirmed"));
        orders.add(new Order("#1230", "Dec 10, 2024", "Sneha Kumar", "2 Items", "₹ 150", "Delivered"));

        OrderAdapter adapter = new OrderAdapter(orders, this);
        ordersRecyclerView.setAdapter(adapter);

        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);
        bottomNavigationView.setSelectedItemId(R.id.navigation_orders);
        bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.navigation_dashboard) {
                startActivity(new Intent(this, FarmerDashboardActivity.class));
                return true;
            } else if (itemId == R.id.navigation_products) {
                startActivity(new Intent(this, AddProductActivity.class));
                return true;
            } else if (itemId == R.id.navigation_orders) {
                return true;
            } else if (itemId == R.id.navigation_profile) {
                startActivity(new Intent(this, EditProfileActivity.class));
                return true;
            }
            return false;
        });
    }

    @Override
    public void onOrderClick(Order order) {
        Intent intent;
        switch (order.getStatus()) {
            case "Pending":
                intent = new Intent(this, OrderPendingActivity.class);
                break;
            case "Confirmed":
                intent = new Intent(this, OrderConfirmedActivity.class);
                break;
            case "Delivered":
                intent = new Intent(this, OrderDeliveredActivity.class);
                break;
            default:
                return;
        }
        intent.putExtra("order", order);
        startActivity(intent);
    }
}
