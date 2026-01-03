package com.example.farmfresh;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class RoleActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_role);

        CardView farmer = findViewById(R.id.cardFarmer);
        CardView consumer = findViewById(R.id.cardConsumer);

        SharedPreferences prefs =
                getSharedPreferences("FarmFreshPrefs", MODE_PRIVATE);

        farmer.setOnClickListener(v -> {
            String email = prefs.getString("email", null);
            String role  = prefs.getString("role", null);
            boolean isSetupComplete =
                    prefs.getBoolean("isFarmerSetupComplete", false);

            Intent intent;

            // ✅ AUTO LOGIN FARMER
            if (email != null && "farmer".equalsIgnoreCase(role)) {
                if (isSetupComplete) {
                    intent = new Intent(
                            RoleActivity.this,
                            FarmerDashboardActivity.class
                    );
                } else {
                    intent = new Intent(
                            RoleActivity.this,
                            FarmDetailsActivity.class
                    );
                }
            } else {
                // ❌ Not logged in as farmer
                intent = new Intent(
                        RoleActivity.this,
                        LoginActivity.class
                );
                intent.putExtra("role", "farmer");
            }

            intent.setFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK |
                            Intent.FLAG_ACTIVITY_CLEAR_TASK
            );
            startActivity(intent);
            finish();
        });

        consumer.setOnClickListener(v -> {
            String email = prefs.getString("email", null);
            String role  = prefs.getString("role", null);

            Intent intent;

            // ✅ AUTO LOGIN CONSUMER
            if (email != null && "consumer".equalsIgnoreCase(role)) {
                intent = new Intent(
                        RoleActivity.this,
                        ConsumerDashboardActivity.class
                );
            } else {
                intent = new Intent(
                        RoleActivity.this,
                        ConsumerLoginActivity.class
                );
                intent.putExtra("role", "consumer");
            }

            intent.setFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK |
                            Intent.FLAG_ACTIVITY_CLEAR_TASK
            );
            startActivity(intent);
            finish();
        });
    }
}
