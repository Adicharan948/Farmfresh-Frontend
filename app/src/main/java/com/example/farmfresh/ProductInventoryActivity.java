package com.example.farmfresh;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.farmfresh.adapter.ProductInventoryAdapter;
import com.example.farmfresh.model.ProductInventory;
import java.util.ArrayList;
import java.util.List;

public class ProductInventoryActivity extends AppCompatActivity implements ProductInventoryAdapter.OnProductListener {

    private RecyclerView productInventoryRecyclerView;
    private ProductInventoryAdapter adapter;
    private List<ProductInventory> productList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_inventory);

        ImageView backButton = findViewById(R.id.back_button);
        backButton.setOnClickListener(v -> finish());

        productInventoryRecyclerView = findViewById(R.id.product_inventory_recycler_view);
        productInventoryRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Add dummy data
        productList.add(new ProductInventory(1, "Fresh Tomatoes", "₹40 / kg", 50, ""));
        productList.add(new ProductInventory(2, "Organic Spinach", "₹30 / kg", 0, ""));
        productList.add(new ProductInventory(3, "Green Beans", "₹50 / kg", 0, ""));
        productList.add(new ProductInventory(4, "Fresh Carrots", "₹35 / kg", 45, ""));

        adapter = new ProductInventoryAdapter(this, productList, this);
        productInventoryRecyclerView.setAdapter(adapter);
    }

    @Override
    public void onEditClick(int position) {
        // Handle edit click
    }

    @Override
    public void onDeleteClick(int position) {
        // Handle delete click
    }
}
