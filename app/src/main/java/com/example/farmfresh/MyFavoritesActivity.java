package com.example.farmfresh;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.appbar.MaterialToolbar;

import java.util.ArrayList;
import java.util.List;

public class MyFavoritesActivity extends AppCompatActivity {

    private RecyclerView favoritesRecyclerView;
    private FavoriteProductAdapter favoriteProductAdapter;
    private List<FavoriteProduct> favoriteProductList;
    private TextView favoritesCountTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_favorites);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> getOnBackPressedDispatcher().onBackPressed());

        favoritesRecyclerView = findViewById(R.id.favorites_recycler_view);
        favoritesCountTextView = findViewById(R.id.favorites_count);
        favoritesRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        favoriteProductList = new ArrayList<>();
        favoriteProductList.add(new FavoriteProduct("Fresh Tomatoes", "Ramesh Farm", 4.8, "In Stock", "₹ 40 per kg", R.drawable.ic_product_tomato));
        favoriteProductList.add(new FavoriteProduct("Organic Spinach", "Green Valley", 4.9, "In Stock", "₹ 30 per kg", R.drawable.ic_product_spinach));
        favoriteProductList.add(new FavoriteProduct("Farm Eggs", "Poultry Fresh", 4.7, "Out of Stock", "₹ 120 per dozen", R.drawable.ic_product_eggs));
        favoriteProductList.add(new FavoriteProduct("Fresh Carrots", "Ramesh Farm", 4.6, "In Stock", "₹ 35 per kg", R.drawable.ic_product_carrot));

        favoriteProductAdapter = new FavoriteProductAdapter(favoriteProductList, () -> updateFavoritesCount());
        favoritesRecyclerView.setAdapter(favoriteProductAdapter);

        updateFavoritesCount();
    }

    private void updateFavoritesCount() {
        favoritesCountTextView.setText(String.valueOf(favoriteProductList.size()));
    }
}
