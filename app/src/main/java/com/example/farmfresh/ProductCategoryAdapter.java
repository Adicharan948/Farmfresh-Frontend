package com.example.farmfresh;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ProductCategoryAdapter
        extends RecyclerView.Adapter<ProductCategoryAdapter.ProductCategoryViewHolder> {

    private List<ProductCategory> categoryList;

    public ProductCategoryAdapter(List<ProductCategory> categoryList) {
        this.categoryList = categoryList;
    }

    @NonNull
    @Override
    public ProductCategoryViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_product_category, parent, false);

        return new ProductCategoryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ProductCategoryViewHolder holder, int position) {

        ProductCategory category = categoryList.get(position);

        holder.categoryImageView.setImageResource(category.getImage());
        holder.categoryNameTextView.setText(category.getName());
        holder.categoryCountTextView.setText(category.getProductCount());
    }

    @Override
    public int getItemCount() {
        return categoryList.size();
    }

    // ---------------- ViewHolder ----------------
    static class ProductCategoryViewHolder extends RecyclerView.ViewHolder {

        ImageView categoryImageView;
        TextView categoryNameTextView;
        TextView categoryCountTextView;

        ProductCategoryViewHolder(@NonNull View itemView) {
            super(itemView);

            categoryImageView = itemView.findViewById(R.id.category_image);
            categoryNameTextView = itemView.findViewById(R.id.category_name);
            categoryCountTextView = itemView.findViewById(R.id.category_count); // ✅ FIX
        }
    }
}
