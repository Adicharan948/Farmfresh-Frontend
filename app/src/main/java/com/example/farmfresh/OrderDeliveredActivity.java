package com.example.farmfresh;

import android.os.Build;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.appbar.MaterialToolbar;

import java.util.ArrayList;
import java.util.List;

public class OrderDeliveredActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_delivered);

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
            TextView customerName = findViewById(R.id.customer_name);

            orderNumber.setText(order.getOrderNumber());
            orderDate.setText(order.getDate());
            totalAmount.setText(order.getTotal());
            customerName.setText(order.getCustomerName());
        }

        RecyclerView orderItemsRecyclerView = findViewById(R.id.order_items_recyclerview);
        orderItemsRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        // TODO: Replace with actual data from the order
        List<OrderItem> orderItems = new ArrayList<>();
        orderItems.add(new OrderItem("Fresh Tomatoes", "2 kg", "₹80", R.drawable.ic_product_tomato));
        orderItems.add(new OrderItem("Organic Spinach", "1 kg", "₹30", R.drawable.ic_product_spinach));
        orderItems.add(new OrderItem("Farm Eggs", "1 dozen", "₹120", R.drawable.ic_product_eggs));

        OrderItemsAdapter adapter = new OrderItemsAdapter(orderItems);
        orderItemsRecyclerView.setAdapter(adapter);
    }
}
