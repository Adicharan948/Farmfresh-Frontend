package com.example.farmfresh;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class FavoriteProductAdapter extends RecyclerView.Adapter<FavoriteProductAdapter.FavoriteProductViewHolder> {

    private List<FavoriteProduct> productList;
    private Runnable onFavoriteRemoved;

    public FavoriteProductAdapter(List<FavoriteProduct> productList, Runnable onFavoriteRemoved) {
        this.productList = productList;
        this.onFavoriteRemoved = onFavoriteRemoved;
    }

    @NonNull
    @Override
    public FavoriteProductViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_favorite_product, parent, false);
        return new FavoriteProductViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FavoriteProductViewHolder holder, int position) {
        FavoriteProduct product = productList.get(position);
        holder.bind(product);
    }

    @Override
    public int getItemCount() {
        return productList.size();
    }

    class FavoriteProductViewHolder extends RecyclerView.ViewHolder {

        private ImageView productImageView, deleteButton;
        private TextView productNameTextView, farmNameTextView, ratingTextView, stockStatusTextView, priceTextView;
        private Button addButton;

        public FavoriteProductViewHolder(@NonNull View itemView) {
            super(itemView);
            productImageView = itemView.findViewById(R.id.product_image);
            productNameTextView = itemView.findViewById(R.id.product_name);
            farmNameTextView = itemView.findViewById(R.id.farm_name);
            ratingTextView = itemView.findViewById(R.id.rating_text);
            stockStatusTextView = itemView.findViewById(R.id.stock_status);
            priceTextView = itemView.findViewById(R.id.price_text);
            addButton = itemView.findViewById(R.id.add_button);
            deleteButton = itemView.findViewById(R.id.delete_button);
        }

        public void bind(FavoriteProduct product) {
            productImageView.setImageResource(product.getImage());
            productNameTextView.setText(product.getName());
            farmNameTextView.setText(product.getFarmName());
            ratingTextView.setText(String.valueOf(product.getRating()));
            stockStatusTextView.setText(product.getStockStatus());
            priceTextView.setText(product.getPrice());

            if (product.getStockStatus().equals("In Stock")) {
                stockStatusTextView.setTextColor(Color.parseColor("#25D366"));
                addButton.setEnabled(true);
                addButton.setText("Add");
            } else {
                stockStatusTextView.setTextColor(Color.RED);
                addButton.setEnabled(false);
                addButton.setText("Out of Stock");
            }

            addButton.setOnClickListener(v -> {
                if (product.getStockStatus().equals("In Stock")) {
                    Toast.makeText(itemView.getContext(), product.getName() + " added to cart", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(itemView.getContext(), "This item is out of stock", Toast.LENGTH_SHORT).show();
                }
            });

            deleteButton.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION) {
                    productList.remove(position);
                    notifyItemRemoved(position);
                    onFavoriteRemoved.run();
                }
            });
        }
    }
}
