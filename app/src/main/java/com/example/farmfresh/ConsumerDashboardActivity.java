package com.example.farmfresh;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.farmfresh.api.ApiClient;
import com.example.farmfresh.model.Cart;
import com.example.farmfresh.model.ProductModel;
import com.example.farmfresh.model.ProductResponse;
import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ConsumerDashboardActivity extends AppCompatActivity {

    private RecyclerView categoryRecyclerView;
    private RecyclerView freshPicksRecyclerView;
    private BottomNavigationView bottomNavigationView;

    private FreshPicksAdapter freshPicksAdapter;
    private final List<ProductModel> freshProducts = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_consumer_dashboard);

        /* ================= SESSION CHECK ================= */
        SharedPreferences prefs =
                getSharedPreferences("FarmFreshPrefs", MODE_PRIVATE);

        String role = prefs.getString("role", "");
        if (!"consumer".equalsIgnoreCase(role)) {
            startActivity(new Intent(this, RoleActivity.class));
            finish();
            return;
        }

        /* ================= VIEWS ================= */
        categoryRecyclerView = findViewById(R.id.category_recycler_view);
        freshPicksRecyclerView = findViewById(R.id.fresh_picks_recycler_view);
        TextView viewAllCategories = findViewById(R.id.view_all_categories);
        TextView viewAllFarmers = findViewById(R.id.view_all_farmers);
        TextView viewAllFreshPicks = findViewById(R.id.view_all_fresh_picks);

        bottomNavigationView = findViewById(R.id.bottom_navigation);

        /* ================= SETUP ================= */
        setupCategoryRecyclerView();
        setupFreshPicksRecyclerView();
        loadConsumerProducts();

        bottomNavigationView.setSelectedItemId(R.id.navigation_dashboard);
        bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.navigation_profile) {
                startActivity(new Intent(this, ProfileActivity.class));
                return true;
            } else if (itemId == R.id.navigation_cart) {
                startActivity(new Intent(this, CartActivity.class));
                return true;
            }
            return false;
        });

        viewAllCategories.setOnClickListener(v -> {
            startActivity(new Intent(ConsumerDashboardActivity.this, ShopByCategoryActivity.class));
        });

        viewAllFarmers.setOnClickListener(v -> {
            // TODO: Create and navigate to the activity that shows all farmers
            Toast.makeText(this, "View all farmers clicked", Toast.LENGTH_SHORT).show();
        });

        viewAllFreshPicks.setOnClickListener(v -> {
            // TODO: Create and navigate to the activity that shows all fresh picks
            Toast.makeText(this, "View all fresh picks clicked", Toast.LENGTH_SHORT).show();
        });

        updateCartBadge();
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateCartBadge();
    }

    private void updateCartBadge() {
        int cartItemCount = Cart.getCartItems().size();
        BadgeDrawable badge = bottomNavigationView.getOrCreateBadge(R.id.navigation_cart);
        if (cartItemCount > 0) {
            badge.setVisible(true);
            badge.setNumber(cartItemCount);
        } else {
            badge.setVisible(false);
        }
    }

    /* ================= CATEGORY ================= */
    private void setupCategoryRecyclerView() {
        categoryRecyclerView.setLayoutManager(
                new LinearLayoutManager(this,
                        LinearLayoutManager.HORIZONTAL, false)
        );

        List<Category> categories = new ArrayList<>();
        categories.add(new Category("Vegetables", R.drawable.ic_category_vegetables));
        categories.add(new Category("Fruits", R.drawable.ic_category_fruits));
        categories.add(new Category("Dairy", R.drawable.ic_category_dairy));

        categoryRecyclerView.setAdapter(new CategoryAdapter(categories));
    }

    /* ================= PRODUCTS ================= */
    private void setupFreshPicksRecyclerView() {
        freshPicksRecyclerView.setLayoutManager(
                new GridLayoutManager(this, 2)
        );
        freshPicksAdapter = new FreshPicksAdapter(freshProducts);
        freshPicksRecyclerView.setAdapter(freshPicksAdapter);
    }

    private void loadConsumerProducts() {
        ApiClient.getClient()
                .getConsumerProducts()
                .enqueue(new Callback<ProductResponse>() {
                    @Override
                    public void onResponse(
                            Call<ProductResponse> call,
                            Response<ProductResponse> response
                    ) {
                        if (response.isSuccessful()
                                && response.body() != null
                                && response.body().isSuccess()) {

                            freshProducts.clear();
                            freshProducts.addAll(
                                    response.body().getProducts()
                            );
                            freshPicksAdapter.notifyDataSetChanged();
                        } else {
                            Toast.makeText(
                                    ConsumerDashboardActivity.this,
                                    "No products available",
                                    Toast.LENGTH_SHORT
                            ).show();
                        }
                    }

                    @Override
                    public void onFailure(Call<ProductResponse> call, Throwable t) {
                        Toast.makeText(
                                ConsumerDashboardActivity.this,
                                "Network error",
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                });
    }

    /* ================= MODELS ================= */
    static class Category {
        String name;
        int icon;

        Category(String name, int icon) {
            this.name = name;
            this.icon = icon;
        }
    }

    /* ================= ADAPTERS ================= */
    static class CategoryAdapter
            extends RecyclerView.Adapter<CategoryAdapter.VH> {

        List<Category> list;

        CategoryAdapter(List<Category> list) {
            this.list = list;
        }

        static class VH extends RecyclerView.ViewHolder {
            ImageView icon;
            TextView name;

            VH(View v) {
                super(v);
                icon = v.findViewById(R.id.category_image);
                name = v.findViewById(R.id.category_name);
            }
        }

        @NonNull
        @Override
        public VH onCreateViewHolder(@NonNull ViewGroup p, int v) {
            return new VH(LayoutInflater.from(p.getContext())
                    .inflate(R.layout.item_category, p, false));
        }

        @Override
        public void onBindViewHolder(@NonNull VH h, int p) {
            Category c = list.get(p);
            h.icon.setImageResource(c.icon);
            h.name.setText(c.name);
        }

        @Override
        public int getItemCount() {
            return list.size();
        }
    }

    static class FreshPicksAdapter
            extends RecyclerView.Adapter<FreshPicksAdapter.VH> {

        List<ProductModel> list;

        FreshPicksAdapter(List<ProductModel> list) {
            this.list = list;
        }

        class VH extends RecyclerView.ViewHolder {
            ImageView image, addToCart;
            TextView name, price;
            RatingBar rating;

            VH(View v) {
                super(v);
                image = v.findViewById(R.id.product_image);
                name = v.findViewById(R.id.product_name);
                price = v.findViewById(R.id.product_price);
                rating = v.findViewById(R.id.product_rating);
                addToCart = v.findViewById(R.id.add_to_cart_button);

                v.setOnClickListener(v1 -> {
                    int pos = getAdapterPosition();
                    if (pos != RecyclerView.NO_POSITION) {
                        ProductModel product = list.get(pos);
                        Intent intent = new Intent(v.getContext(), ConsumerProductDetailsActivity.class);
                        intent.putExtra("product", product);
                        v.getContext().startActivity(intent);
                    }
                });
            }
        }

        @NonNull
        @Override
        public VH onCreateViewHolder(@NonNull ViewGroup p, int v) {
            return new VH(LayoutInflater.from(p.getContext())
                    .inflate(R.layout.item_fresh_pick, p, false));
        }

        @Override
        public void onBindViewHolder(@NonNull VH h, int p) {
            ProductModel pr = list.get(p);
            h.name.setText(pr.getName());
            h.price.setText(pr.getPriceText());
            h.rating.setRating(4.5f);
        }

        @Override
        public int getItemCount() {
            return list.size();
        }
    }
}
