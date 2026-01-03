package com.example.farmfresh;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.appbar.MaterialToolbar;

import java.util.ArrayList;
import java.util.List;

public class SelectCategoryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_select_category);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(
                v -> getOnBackPressedDispatcher().onBackPressed()
        );

        RecyclerView recyclerView = findViewById(R.id.category_recycler_view);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));

        List<Category> categories = new ArrayList<>();

        categories.add(new Category("Vegetables", R.drawable.ic_vegetables, "vegetables"));
        categories.add(new Category("Fruits", R.drawable.ic_fruits, "fruits"));
        categories.add(new Category("Dairy", R.drawable.ic_dairy, "dairy"));
        categories.add(new Category("Grains", R.drawable.ic_grains, "grains"));
        categories.add(new Category("Poultry", R.drawable.ic_poultry, "poultry"));
        categories.add(new Category("Other", R.drawable.ic_other, "other"));

        CategoryAdapter adapter = new CategoryAdapter(this, categories);
        recyclerView.setAdapter(adapter);
    }
}
