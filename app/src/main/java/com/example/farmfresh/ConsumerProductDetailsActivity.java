package com.example.farmfresh;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.example.farmfresh.model.Cart;
import com.example.farmfresh.model.ProductModel;

public class ConsumerProductDetailsActivity extends AppCompatActivity {

    private int quantity = 1;
    private ProductModel product;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_consumer_product_details);

        ImageView productImageView = findViewById(R.id.product_image_view);
        TextView productNameTextView = findViewById(R.id.product_name_text_view);
        TextView productSubtitleTextView = findViewById(R.id.product_subtitle_text_view);
        TextView productPriceTextView = findViewById(R.id.product_price_text_view);
        TextView productRatingTextView = findViewById(R.id.product_rating_text_view);
        TextView productReviewCountTextView = findViewById(R.id.product_review_count_text_view);
        TextView productDescriptionTextView = findViewById(R.id.product_description_text_view);
        Button decrementButton = findViewById(R.id.decrement_button);
        TextView quantityTextView = findViewById(R.id.quantity_text_view);
        Button incrementButton = findViewById(R.id.increment_button);
        Button addToCartButton = findViewById(R.id.add_to_cart_button);

        product = getIntent().getParcelableExtra("product");

        if (product != null) {
            Glide.with(this).load(product.getImageUrl()).into(productImageView);
            productNameTextView.setText(product.getName());
            productPriceTextView.setText(product.getPriceText());
            productDescriptionTextView.setText(product.getDescription());

            // You can add more details to your model for these fields
            productSubtitleTextView.setText("Locally grown, pesticide-free");
            productRatingTextView.setText("4.8");
            productReviewCountTextView.setText("(156 reviews)");
        }

        decrementButton.setOnClickListener(v -> {
            if (quantity > 1) {
                quantity--;
                quantityTextView.setText(String.valueOf(quantity));
            }
        });

        incrementButton.setOnClickListener(v -> {
            quantity++;
            quantityTextView.setText(String.valueOf(quantity));
        });

        addToCartButton.setOnClickListener(v -> {
            if (product != null) {
                Cart.addProduct(product, quantity);
                Toast.makeText(this, quantity + " " + product.getName() + " added to cart!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Product not available", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
