package com.example.farmfresh;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.List;

public class RecentProductAdapter
        extends RecyclerView.Adapter<RecentProductAdapter.RecentProductViewHolder> {

    private List<RecentProduct> productList;

    public RecentProductAdapter(List<RecentProduct> productList) {
        this.productList = productList;
    }

    @NonNull
    @Override
    public RecentProductViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType
    ) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_recent_product, parent, false);
        return new RecentProductViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull RecentProductViewHolder holder,
            int position
    ) {
        holder.bind(productList.get(position));
    }

    @Override
    public int getItemCount() {
        return productList.size();
    }

    class RecentProductViewHolder extends RecyclerView.ViewHolder {

        private ImageView productImageView;
        private TextView productNameTextView, priceTextView, stockTextView;

        public RecentProductViewHolder(@NonNull View itemView) {
            super(itemView);
            productImageView = itemView.findViewById(R.id.product_image);
            productNameTextView = itemView.findViewById(R.id.product_name);
            priceTextView = itemView.findViewById(R.id.price_text);
            stockTextView = itemView.findViewById(R.id.stock_text);
        }

        public void bind(RecentProduct product) {

            // ✅ LOAD IMAGE FROM SERVER (URL)
            Glide.with(itemView.getContext())
                    .load(product.getImageUrl())
                    .placeholder(R.drawable.ic_product_placeholder)
                    .error(R.drawable.ic_product_placeholder)
                    .into(productImageView);

            productNameTextView.setText(product.getName());
            priceTextView.setText(product.getPrice());
            stockTextView.setText(product.getStock());
        }
    }
}
