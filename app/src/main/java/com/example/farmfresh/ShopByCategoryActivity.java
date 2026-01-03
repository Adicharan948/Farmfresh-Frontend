package com.example.farmfresh;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class ShopByCategoryActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private CategoryAdapter adapter;
    private List<Category> categoryList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_shop_by_category);

        Toolbar toolbar = findViewById(R.id.toolbar);
        if (toolbar != null) {
            setSupportActionBar(toolbar);
            toolbar.setNavigationOnClickListener(v -> finish());
        }

        recyclerView = findViewById(R.id.categoryRecyclerView);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));

        categoryList = new ArrayList<>();
        categoryList.add(new Category("Vegetables", R.drawable.ic_category_vegetables, "45 products"));
        categoryList.add(new Category("Fruits", R.drawable.ic_category_fruits, "32 products"));
        categoryList.add(new Category("Dairy", R.drawable.ic_category_dairy, "18 products"));
        categoryList.add(new Category("Grains", R.drawable.ic_category_grains, "24 products"));

        adapter = new CategoryAdapter(this, categoryList);
        recyclerView.setAdapter(adapter);
    }
}
