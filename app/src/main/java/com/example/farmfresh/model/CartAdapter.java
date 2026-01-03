package com.example.farmfresh.model;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.farmfresh.R;

import java.util.List;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.ViewHolder> {

    private final Context context;
    private final List<ProductModel> cartItems;
    private final CartInteractionListener listener;

    public interface CartInteractionListener {
        void onQuantityChanged();
        void onItemRemoved(ProductModel product);
    }

    public CartAdapter(Context context, List<ProductModel> cartItems, CartInteractionListener listener) {
        this.context = context;
        this.cartItems = cartItems;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.cart_item_layout, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ProductModel product = cartItems.get(position);
        holder.productName.setText(product.getName());
        holder.productFarm.setText("Ramesh Farm"); // You might want to add this to your ProductModel
        holder.productPricePerUnit.setText(product.getPriceText());

        int quantity = Integer.parseInt(product.getQuantity());
        holder.quantityTextView.setText(String.valueOf(quantity));

        double price = Double.parseDouble(product.getPrice());
        holder.totalItemPrice.setText("₹" + (price * quantity));


        Glide.with(context).load(product.getImageUrl()).into(holder.productImage);

        holder.incrementButton.setOnClickListener(v -> {
            int currentQuantity = Integer.parseInt(holder.quantityTextView.getText().toString());
            currentQuantity++;
            holder.quantityTextView.setText(String.valueOf(currentQuantity));
            product.setQuantity(String.valueOf(currentQuantity));
            holder.totalItemPrice.setText("₹" + (price * currentQuantity));
            if (listener != null) {
                listener.onQuantityChanged();
            }
        });

        holder.decrementButton.setOnClickListener(v -> {
            int currentQuantity = Integer.parseInt(holder.quantityTextView.getText().toString());
            if (currentQuantity > 1) {
                currentQuantity--;
                holder.quantityTextView.setText(String.valueOf(currentQuantity));
                product.setQuantity(String.valueOf(currentQuantity));
                holder.totalItemPrice.setText("₹" + (price * currentQuantity));
                if (listener != null) {
                    listener.onQuantityChanged();
                }
            }
        });

        holder.deleteItem.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemRemoved(product);
            }
        });
    }

    @Override
    public int getItemCount() {
        return cartItems.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView productImage, deleteItem;
        TextView productName, productFarm, productPricePerUnit, quantityTextView, totalItemPrice;
        Button incrementButton, decrementButton;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            productImage = itemView.findViewById(R.id.product_image);
            productName = itemView.findViewById(R.id.product_name);
            productFarm = itemView.findViewById(R.id.product_farm);
            productPricePerUnit = itemView.findViewById(R.id.product_price_per_unit);
            quantityTextView = itemView.findViewById(R.id.quantity_text_view);
            totalItemPrice = itemView.findViewById(R.id.total_item_price);
            incrementButton = itemView.findViewById(R.id.increment_button);
            decrementButton = itemView.findViewById(R.id.decrement_button);
            deleteItem = itemView.findViewById(R.id.delete_item);
        }
    }
}
