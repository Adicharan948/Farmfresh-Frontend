package com.example.farmfresh;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.farmfresh.model.Coupon;
import com.example.farmfresh.model.CouponAdapter;

import java.util.ArrayList;
import java.util.List;

public class ApplyCouponActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_apply_coupon);

        RecyclerView couponsRecyclerView = findViewById(R.id.coupons_recycler_view);
        couponsRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<Coupon> couponList = new ArrayList<>();
        couponList.add(new Coupon("FRESH50", "₹50 off on orders above ₹200", "50"));
        couponList.add(new Coupon("ORGANIC100", "₹100 off on organic products", "100"));
        couponList.add(new Coupon("FIRSTORDER", "₹150 off on first order", "150"));

        CouponAdapter couponAdapter = new CouponAdapter(this, couponList);
        couponsRecyclerView.setAdapter(couponAdapter);
    }
}
