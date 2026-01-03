package com.example.farmfresh;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.farmfresh.api.ApiClient;
import com.example.farmfresh.api.ApiService;
import com.example.farmfresh.model.ProductResponse;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;

import java.util.Arrays;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProductDetailsActivity extends AppCompatActivity {

    private EditText nameEt, descEt, priceEt, qtyEt;
    private Spinner unitSpinner;
    private String category;
    private MaterialButton continueBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_details);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        ImageView categoryImage = findViewById(R.id.category_image);
        TextView categoryName = findViewById(R.id.category_name);

        category = getIntent().getStringExtra("category_name");
        int imageRes = getIntent().getIntExtra("category_image", 0);

        categoryName.setText(category);
        if (imageRes != 0) categoryImage.setImageResource(imageRes);

        nameEt = findViewById(R.id.et_product_name);
        descEt = findViewById(R.id.et_description);
        priceEt = findViewById(R.id.et_price);
        qtyEt = findViewById(R.id.et_quantity);
        unitSpinner = findViewById(R.id.spinner_unit);

        List<String> units = Arrays.asList("kg", "g", "litre", "piece");
        unitSpinner.setAdapter(
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_dropdown_item,
                        units
                )
        );

        continueBtn = findViewById(R.id.btn_continue_photos);
        continueBtn.setOnClickListener(v -> createProduct());
    }

    private void createProduct() {

        String name = nameEt.getText().toString().trim();
        String desc = descEt.getText().toString().trim();
        String priceStr = priceEt.getText().toString().trim();
        String qtyStr = qtyEt.getText().toString().trim();
        String unit = unitSpinner.getSelectedItem().toString();

        if (name.isEmpty() || priceStr.isEmpty() || qtyStr.isEmpty()) {
            toast("All fields are required");
            return;
        }

        double price;
        int quantity;

        try {
            price = Double.parseDouble(priceStr);
            quantity = Integer.parseInt(qtyStr);
        } catch (NumberFormatException e) {
            toast("Enter valid price and quantity");
            return;
        }

        SharedPreferences prefs =
                getSharedPreferences("FarmFreshPrefs", MODE_PRIVATE);

        int farmerId = prefs.getInt("user_id", 0);

        if (farmerId == 0) {
            toast("Session expired. Please login again.");
            return;
        }

        continueBtn.setEnabled(false);

        ApiService api = ApiClient.getClient();

        api.createProduct(
                farmerId,
                name,
                desc,
                String.valueOf(price),
                unit,
                String.valueOf(quantity),
                category
        ).enqueue(new Callback<ProductResponse>() {

            @Override
            public void onResponse(
                    Call<ProductResponse> call,
                    Response<ProductResponse> response
            ) {
                continueBtn.setEnabled(true);

                if (!response.isSuccessful() || response.body() == null) {
                    toast("Server error");
                    return;
                }

                ProductResponse res = response.body();

                if (!res.isSuccess()) {
                    toast(res.getMessage());
                    return;
                }

                int productId = res.getProductId();

                Intent intent = new Intent(
                        ProductDetailsActivity.this,
                        ProductPhotosActivity.class
                );
                intent.putExtra("product_id", productId);
                startActivity(intent);
                finish(); // ✅ VERY IMPORTANT
            }

            @Override
            public void onFailure(Call<ProductResponse> call, Throwable t) {
                continueBtn.setEnabled(true);
                toast("Network error: " + t.getMessage());
            }
        });
    }

    private void toast(String msg) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
    }
}
