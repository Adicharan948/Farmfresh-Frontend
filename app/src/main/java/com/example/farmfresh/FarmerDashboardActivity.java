package com.example.farmfresh;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.farmfresh.api.ApiClient;
import com.example.farmfresh.api.ApiService;
import com.example.farmfresh.model.FarmProfileResponse;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class FarmerDashboardActivity extends AppCompatActivity {

    private RecyclerView recentOrdersRecyclerView;
    private Button addProductButton, viewOrdersButton;
    private BottomNavigationView bottomNavigationView;
    private TextView farmNameText, locationText, viewAllOrders;
    private CardView ratingCard, productsCard;

    private int userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_farmer_dashboard);

        /* ================= SESSION CHECK ================= */
        SharedPreferences prefs =
                getSharedPreferences("FarmFreshPrefs", MODE_PRIVATE);

        userId = prefs.getInt("user_id", 0);
        String role = prefs.getString("role", "");

        if (userId == 0 || !"farmer".equalsIgnoreCase(role)) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        /* ================= FIND VIEWS ================= */
        recentOrdersRecyclerView = findViewById(R.id.recent_orders_recycler_view);
        addProductButton = findViewById(R.id.add_product_button);
        viewOrdersButton = findViewById(R.id.view_orders_button);
        bottomNavigationView = findViewById(R.id.bottom_navigation);
        locationText = findViewById(R.id.location_text);
        farmNameText = findViewById(R.id.farm_name_text); // 🔥 ADD THIS ID
        viewAllOrders = findViewById(R.id.view_all_orders);
        ratingCard = findViewById(R.id.rating_card);
        productsCard = findViewById(R.id.products_card);

        /* ================= LOAD FARM HEADER ================= */
        loadFarmHeader();

        /* ================= RECYCLER ================= */
        setupRecentOrdersRecyclerView();

        /* ================= ACTIONS ================= */
        addProductButton.setOnClickListener(v ->
                startActivity(new Intent(this, AddProductActivity.class))
        );

        viewOrdersButton.setOnClickListener(v ->
                startActivity(new Intent(this, OrdersActivity.class))
        );

        if (viewAllOrders != null) {
            viewAllOrders.setOnClickListener(v ->
                    startActivity(new Intent(this, OrdersActivity.class))
            );
        }

        ratingCard.setOnClickListener(v ->
                startActivity(new Intent(this, RatingsReviewsActivity.class))
        );

        productsCard.setOnClickListener(v ->
                startActivity(new Intent(this, ProductInventoryActivity.class))
        );

        /* ================= BOTTOM NAV ================= */
        bottomNavigationView.setSelectedItemId(R.id.navigation_dashboard);
        bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();

            if (itemId == R.id.navigation_dashboard) {
                return true;
            } else if (itemId == R.id.navigation_products) {
                startActivity(new Intent(this, ProductInventoryActivity.class));
                return true;
            } else if (itemId == R.id.navigation_orders) {
                startActivity(new Intent(this, OrdersActivity.class));
                return true;
            } else if (itemId == R.id.navigation_profile) {
                startActivity(new Intent(this, EditProfileActivity.class));
                return true;
            }
            return false;
        });
    }

    /* ================= LOAD FARM HEADER ================= */
    private void loadFarmHeader() {

        ApiService api = ApiClient.getClient();

        api.getFarmProfile(userId)
                .enqueue(new Callback<FarmProfileResponse>() {
                    @Override
                    public void onResponse(
                            Call<FarmProfileResponse> call,
                            Response<FarmProfileResponse> response
                    ) {
                        if (response.isSuccessful()
                                && response.body() != null
                                && response.body().isSuccess()) {

                            FarmProfileResponse.Profile p =
                                    response.body().getProfile();

                            farmNameText.setText(p.getFarmName());
                            locationText.setText("📍 " + p.getLocation());
                        } else {
                            locationText.setText("📍 Location not set");
                        }
                    }

                    @Override
                    public void onFailure(
                            Call<FarmProfileResponse> call,
                            Throwable t
                    ) {
                        locationText.setText("📍 Location not set");
                    }
                });
    }

    /* ================= RECENT ORDERS ================= */
    private void setupRecentOrdersRecyclerView() {
        recentOrdersRecyclerView.setLayoutManager(
                new LinearLayoutManager(this)
        );

        List<Order> orders = new ArrayList<>();
        orders.add(new Order("#1234", "Priya Sharma", "3 items", "₹210", true));
        orders.add(new Order("#1235", "Rahul Verma", "5 items", "₹450", false));

        recentOrdersRecyclerView.setAdapter(new OrderAdapter(orders));
    }

    /* ================= MODELS ================= */
    private static class Order {
        String orderNumber, customerName, itemCount, total;
        boolean isPending;

        Order(String orderNumber, String customerName,
              String itemCount, String total, boolean isPending) {
            this.orderNumber = orderNumber;
            this.customerName = customerName;
            this.itemCount = itemCount;
            this.total = total;
            this.isPending = isPending;
        }
    }

    /* ================= ADAPTER ================= */
    private static class OrderAdapter
            extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

        private final List<Order> orders;

        OrderAdapter(List<Order> orders) {
            this.orders = orders;
        }

        @Override
        public int getItemViewType(int position) {
            return orders.get(position).isPending ? 0 : 1;
        }

        @NonNull
        @Override
        public RecyclerView.ViewHolder onCreateViewHolder(
                @NonNull ViewGroup parent, int viewType
        ) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(
                            viewType == 0
                                    ? R.layout.item_order_pending
                                    : R.layout.item_order_confirmed,
                            parent,
                            false
                    );
            return new RecyclerView.ViewHolder(view) {};
        }

        @Override
        public void onBindViewHolder(
                @NonNull RecyclerView.ViewHolder holder, int position
        ) {
            // demo
        }

        @Override
        public int getItemCount() {
            return orders.size();
        }
    }
}
