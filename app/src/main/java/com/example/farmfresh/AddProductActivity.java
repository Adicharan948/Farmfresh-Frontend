package com.example.farmfresh;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Toast;

import com.example.farmfresh.api.ApiClient;
import com.example.farmfresh.api.ApiService;
import com.example.farmfresh.model.ProductModel;
import com.example.farmfresh.model.ProductResponse;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AddProductActivity extends AppCompatActivity {

    private RecyclerView recentProductsRecyclerView;
    private RecentProductAdapter adapter;
    private List<RecentProduct> recentProducts;
    private int farmerId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_product);

        /* ================= SESSION CHECK ================= */
        SharedPreferences prefs =
                getSharedPreferences("FarmFreshPrefs", MODE_PRIVATE);

        farmerId = prefs.getInt("user_id", 0);
        String role = prefs.getString("role", "");

        if (farmerId == 0 || !"farmer".equalsIgnoreCase(role)) {
            Toast.makeText(this,
                    "Farmer not logged in",
                    Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        /* ================= TOOLBAR ================= */
        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(
                v -> getOnBackPressedDispatcher().onBackPressed()
        );

        /* ================= ADD PRODUCT BUTTON ================= */
        MaterialButton addNewProductButton =
                findViewById(R.id.add_new_product_button);

        addNewProductButton.setOnClickListener(v ->
                startActivity(new Intent(
                        AddProductActivity.this,
                        SelectCategoryActivity.class
                ))
        );

        /* ================= RECYCLERVIEW ================= */
        recentProductsRecyclerView =
                findViewById(R.id.recent_products_recycler_view);

        recentProductsRecyclerView.setLayoutManager(
                new LinearLayoutManager(this)
        );

        recentProducts = new ArrayList<>();
        adapter = new RecentProductAdapter(recentProducts);
        recentProductsRecyclerView.setAdapter(adapter);

        /* ================= LOAD PRODUCTS ================= */
        loadRecentProducts();
    }

    private void loadRecentProducts() {

        ApiService apiService = ApiClient.getClient();

        apiService.getFarmerProducts(farmerId)
                .enqueue(new Callback<ProductResponse>() {

                    @Override
                    public void onResponse(Call<ProductResponse> call,
                                           Response<ProductResponse> response) {

                        if (response.isSuccessful()
                                && response.body() != null
                                && response.body().isSuccess()
                                && response.body().getProducts() != null) {

                            recentProducts.clear();

                            for (ProductModel product :
                                    response.body().getProducts()) {

                                recentProducts.add(
                                        new RecentProduct(
                                                product.getName(),
                                                "₹" + product.getPrice()
                                                        + " / " + product.getUnit(),
                                                "Stock: " + product.getQuantity(),
                                                product.getImageUrl()
                                        )
                                );
                            }

                            adapter.notifyDataSetChanged();

                        } else {
                            Toast.makeText(
                                    AddProductActivity.this,
                                    "No products available",
                                    Toast.LENGTH_SHORT
                            ).show();
                        }
                    }

                    @Override
                    public void onFailure(Call<ProductResponse> call, Throwable t) {
                        Toast.makeText(
                                AddProductActivity.this,
                                "API Error: " + t.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();
                    }
                });
    }
}
