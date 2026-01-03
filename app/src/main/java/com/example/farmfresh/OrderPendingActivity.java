package com.example.farmfresh;

import android.os.Build;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;

public class OrderPendingActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_pending);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> getOnBackPressedDispatcher().onBackPressed());

        Order order = null;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            order = getIntent().getSerializableExtra("order", Order.class);
        } else {
            order = (Order) getIntent().getSerializableExtra("order");
        }

        if (order != null) {
            TextView orderNumber = findViewById(R.id.order_number);
            TextView orderDate = findViewById(R.id.order_date);
            TextView totalAmount = findViewById(R.id.total_amount);

            orderNumber.setText(order.getOrderNumber());
            orderDate.setText(order.getDate());
            totalAmount.setText(order.getTotal());
        }
    }
}
