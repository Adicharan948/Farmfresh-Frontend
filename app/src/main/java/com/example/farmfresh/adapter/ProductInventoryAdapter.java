package com.example.farmfresh.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.farmfresh.R;
import com.example.farmfresh.model.ProductInventory;
import java.util.List;

public class ProductInventoryAdapter extends RecyclerView.Adapter<ProductInventoryAdapter.ViewHolder> {

    private final Context context;
    private final List<ProductInventory> productList;
    private final OnProductListener onProductListener;

    public ProductInventoryAdapter(Context context, List<ProductInventory> productList, OnProductListener onProductListener) {
        this.context = context;
        this.productList = productList;
        this.onProductListener = onProductListener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_product_inventory, parent, false);
        return new ViewHolder(view, onProductListener);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ProductInventory product = productList.get(position);

        holder.productName.setText(product.getName());
        holder.productPrice.setText(product.getPrice());

        if (product.getStock() > 0) {
            holder.stockStatus.setText("In Stock ( " + product.getStock() + " ) ");
            holder.stockStatus.setTextColor(ContextCompat.getColor(context, android.R.color.holo_green_dark));
        } else {
            holder.stockStatus.setText("Out of Stock");
            holder.stockStatus.setTextColor(ContextCompat.getColor(context, android.R.color.holo_red_dark));
        }

        Glide.with(context).load(product.getImageUrl()).into(holder.productImage);
    }

    @Override
    public int getItemCount() {
        return productList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        ImageView productImage, editProduct, deleteProduct;
        TextView productName, productPrice, stockStatus;
        OnProductListener onProductListener;

        public ViewHolder(@NonNull View itemView, OnProductListener onProductListener) {
            super(itemView);
            productImage = itemView.findViewById(R.id.product_image);
            productName = itemView.findViewById(R.id.product_name);
            productPrice = itemView.findViewById(R.id.product_price);
            stockStatus = itemView.findViewById(R.id.stock_status);
            editProduct = itemView.findViewById(R.id.edit_product);
            deleteProduct = itemView.findViewById(R.id.delete_product);
            this.onProductListener = onProductListener;

            editProduct.setOnClickListener(this);
            deleteProduct.setOnClickListener(this);
        }

        @Override
        public void onClick(View v) {
            if (v.getId() == R.id.edit_product) {
                onProductListener.onEditClick(getAdapterPosition());
            } else if (v.getId() == R.id.delete_product) {
                onProductListener.onDeleteClick(getAdapterPosition());
            }
        }
    }

    public interface OnProductListener {
        void onEditClick(int position);
        void onDeleteClick(int position);
    }
}
