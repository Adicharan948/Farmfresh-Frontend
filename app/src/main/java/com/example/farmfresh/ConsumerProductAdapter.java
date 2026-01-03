package com.example.farmfresh;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.farmfresh.model.ProductModel;

import java.util.List;

public class ConsumerProductAdapter
        extends RecyclerView.Adapter<ConsumerProductAdapter.ViewHolder> {

    private List<ProductModel> list;

    public ConsumerProductAdapter(List<ProductModel> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType
    ) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_consumer_product, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder,
            int position
    ) {
        ProductModel p = list.get(position);

        // ✅ USE GETTERS (FIX)
        holder.name.setText(p.getName());
        holder.price.setText("₹" + p.getPrice() + " / " + p.getUnit());
        holder.stock.setText("Available: " + p.getQuantity());

        // ✅ LOAD IMAGE FROM SERVER
        Glide.with(holder.itemView.getContext())
                .load(p.getImageUrl())
                .placeholder(R.drawable.ic_product_placeholder)
                .error(R.drawable.ic_product_placeholder)
                .into(holder.image);
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        TextView name, price, stock;
        ImageView image;

        ViewHolder(View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.productName);
            price = itemView.findViewById(R.id.productPrice);
            stock = itemView.findViewById(R.id.productStock);
            image = itemView.findViewById(R.id.productImage);
        }
    }
}
