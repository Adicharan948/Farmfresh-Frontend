package com.example.farmfresh;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class CategoryProductsActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    TextView subtitleText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category_products);

        String category = getIntent().getStringExtra("category");

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        toolbar.setTitle(category);
        toolbar.setNavigationOnClickListener(v -> finish());

        subtitleText = findViewById(R.id.subtitle_text);
        recyclerView = findViewById(R.id.products_recycler_view);

        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));

        List<Product> products = getProductsByCategory(category);
        subtitleText.setText(products.size() + " fresh picks in " + category);

        recyclerView.setAdapter(new CategoryProductsAdapter(products));
    }

    private List<Product> getProductsByCategory(String category) {

        List<Product> list = new ArrayList<>();

        switch (category) {

            case "Vegetables":
                list.add(new Product("Fresh Tomatoes", "₹30", R.drawable.ic_product_tomato, 4.8f));
                list.add(new Product("Organic Spinach", "₹50", R.drawable.ic_product_spinach, 4.9f));
                list.add(new Product("Fresh Carrots", "₹35", R.drawable.ic_product_carrot, 4.8f));
                list.add(new Product("Green Beans", "₹45", R.drawable.ic_green_beans, 4.7f));
                break;

            case "Fruits":
                list.add(new Product("Fresh Apples", "₹120", R.drawable.ic_fresh_apples, 4.9f));
                list.add(new Product("Ripe Banana", "₹40", R.drawable.ic_banana, 4.7f));
                list.add(new Product("Sweet Oranges", "₹60", R.drawable.ic_oranges, 4.8f));
                list.add(new Product("Fresh Mangoes", "₹150", R.drawable.ic_mangoes, 4.9f));
                break;

            case "Dairy":
                list.add(new Product("Fresh Milk", "₹60", R.drawable.ic_product_milk, 4.6f));
                list.add(new Product("Farm Butter", "₹450", R.drawable.ic_butter, 4.8f));
                list.add(new Product("Fresh Yogurt", "₹50", R.drawable.ic_yogukart, 4.7f));
                list.add(new Product("Cottage Cheese", "₹80", R.drawable.ic_cheese, 4.9f));
                break;

            case "Grains":
                list.add(new Product("Organic Rice", "₹60", R.drawable.ic_organic_rice, 4.8f));
                list.add(new Product("Wheat Flour", "₹40", R.drawable.ic_wheatfloor, 4.7f));
                list.add(new Product("Brown Rice", "₹80", R.drawable.ic_brownrice, 4.9f));
                list.add(new Product("Quinoa", "₹200", R.drawable.ic_quinoa, 4.8f));
                break;
        }

        return list;
    }

    // Product Model
    static class Product {
        String name;
        String price;
        int image;
        float rating;

        public Product(String name, String price, int image, float rating) {
            this.name = name;
            this.price = price;
            this.image = image;
            this.rating = rating;
        }
    }

    // Product Adapter
    static class CategoryProductsAdapter extends RecyclerView.Adapter<CategoryProductsAdapter.ViewHolder> {

        private List<Product> productList;

        public CategoryProductsAdapter(List<Product> productList) {
            this.productList = productList;
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_fresh_pick, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            Product product = productList.get(position);
            holder.productName.setText(product.name);
            holder.productPrice.setText(product.price);
            holder.productImage.setImageResource(product.image);
            holder.productRating.setRating(product.rating);
        }

        @Override
        public int getItemCount() {
            return productList.size();
        }

        static class ViewHolder extends RecyclerView.ViewHolder {
            ImageView productImage;
            TextView productName;
            TextView productPrice;
            RatingBar productRating;

            public ViewHolder(@NonNull View itemView) {
                super(itemView);
                productImage = itemView.findViewById(R.id.product_image);
                productName = itemView.findViewById(R.id.product_name);
                productPrice = itemView.findViewById(R.id.product_price);
                productRating = itemView.findViewById(R.id.product_rating);
            }
        }
    }
}
