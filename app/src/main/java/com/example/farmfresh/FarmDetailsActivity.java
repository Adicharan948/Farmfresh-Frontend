package com.example.farmfresh;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.farmfresh.api.ApiClient;
import com.example.farmfresh.api.ApiService;
import com.example.farmfresh.model.ApiResponse;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class FarmDetailsActivity extends AppCompatActivity {

    private EditText farmNameInput, locationInput, farmDescriptionInput;
    private Button continueButton;
    private int userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_farm_details);

        farmNameInput = findViewById(R.id.farm_name_input);
        locationInput = findViewById(R.id.location_input);
        farmDescriptionInput = findViewById(R.id.farm_description_input);
        continueButton = findViewById(R.id.continue_button);
        ImageView backArrow = findViewById(R.id.back_arrow);

        SharedPreferences prefs =
                getSharedPreferences("FarmFreshPrefs", MODE_PRIVATE);

        userId = prefs.getInt("user_id", 0);
        if (userId == 0) {
            Toast.makeText(
                    this,
                    "Session expired. Please login again.",
                    Toast.LENGTH_SHORT
            ).show();
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        backArrow.setOnClickListener(v -> finish());
        continueButton.setOnClickListener(v -> saveFarmDetails());
    }

    private void saveFarmDetails() {

        String farmName = farmNameInput.getText().toString().trim();
        String location = locationInput.getText().toString().trim();
        String description = farmDescriptionInput.getText().toString().trim();

        if (farmName.isEmpty() || location.isEmpty()) {
            Toast.makeText(
                    this,
                    "Farm name and location are required",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        continueButton.setEnabled(false);

        ApiService api = ApiClient.getClient();
        api.saveFarmProfile(userId, farmName, location, description)
                .enqueue(new Callback<ApiResponse>() {
                    @Override
                    public void onResponse(
                            Call<ApiResponse> call,
                            Response<ApiResponse> response
                    ) {

                        continueButton.setEnabled(true);

                        if (!response.isSuccessful() || response.body() == null) {
                            Toast.makeText(
                                    FarmDetailsActivity.this,
                                    "Server error",
                                    Toast.LENGTH_SHORT
                            ).show();
                            return;
                        }

                        ApiResponse res = response.body();

                        if (res.isSuccess()) {

                            // ✅ SAVE FARM DETAILS LOCALLY (CRITICAL FIX)
                            SharedPreferences.Editor editor =
                                    getSharedPreferences(
                                            "FarmFreshPrefs",
                                            MODE_PRIVATE
                                    ).edit();

                            editor.putString("farm_name", farmName);
                            editor.putString("farm_location", location);
                            editor.putString("farm_description", description);
                            editor.putBoolean("isFarmerSetupComplete_" + userId, true);
                            editor.apply();

                            startActivity(new Intent(
                                    FarmDetailsActivity.this,
                                    FarmSpecialitiesActivity.class
                            ));
                            finish();

                        } else {
                            Toast.makeText(
                                    FarmDetailsActivity.this,
                                    res.getMessage(),
                                    Toast.LENGTH_SHORT
                            ).show();
                        }
                    }

                    @Override
                    public void onFailure(Call<ApiResponse> call, Throwable t) {
                        continueButton.setEnabled(true);
                        Toast.makeText(
                                FarmDetailsActivity.this,
                                "Network error",
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                });
    }
}
