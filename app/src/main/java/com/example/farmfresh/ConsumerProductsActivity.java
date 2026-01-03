package com.example.farmfresh;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.widget.Toast;

import com.example.farmfresh.api.ApiClient;
import com.example.farmfresh.api.ApiService;
import com.example.farmfresh.model.ProductModel;
import com.example.farmfresh.model.ProductResponse;
import com.google.android.material.appbar.MaterialToolbar;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ConsumerProductsActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    ConsumerProductAdapter adapter;
    List<ProductModel> productList;

    // ⚠️ TEMP – replace later with dynamic farmer id
    private final int FARMER_ID = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_consumer_products);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        recyclerView = findViewById(R.id.productsRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        productList = new ArrayList<>();
        adapter = new ConsumerProductAdapter(productList);
        recyclerView.setAdapter(adapter);

        loadProducts();
    }

    private void loadProducts() {

        ApiService apiService = ApiClient.getClient();

        apiService.getFarmerProducts(FARMER_ID)
                .enqueue(new Callback<ProductResponse>() {
                    @Override
                    public void onResponse(
                            Call<ProductResponse> call,
                            Response<ProductResponse> response
                    ) {

                        if (response.isSuccessful()
                                && response.body() != null
                                && response.body().isSuccess()) {

                            productList.clear();
                            productList.addAll(response.body().getProducts());
                            adapter.notifyDataSetChanged();

                        } else {
                            Toast.makeText(
                                    ConsumerProductsActivity.this,
                                    "No products found",
                                    Toast.LENGTH_SHORT
                            ).show();
                        }
                    }

                    @Override
                    public void onFailure(
                            Call<ProductResponse> call,
                            Throwable t
                    ) {
                        Toast.makeText(
                                ConsumerProductsActivity.this,
                                "API Error: " + t.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();
                    }
                });
    }
}
