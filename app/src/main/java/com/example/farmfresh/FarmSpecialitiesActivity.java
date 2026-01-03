package com.example.farmfresh;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

import com.example.farmfresh.api.ApiClient;
import com.example.farmfresh.model.ApiResponse;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class FarmSpecialitiesActivity extends AppCompatActivity {

    private GridLayout gridLayout;
    private Button continueButton, backButton;
    private final ArrayList<String> selectedSpecialities = new ArrayList<>();
    private int userId; // ✅ CLASS VARIABLE

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_farm_specialities);

        gridLayout = findViewById(R.id.specialties_grid);
        continueButton = findViewById(R.id.continue_button);
        backButton = findViewById(R.id.back_button);

        // ✅ READ SESSION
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

        // ✅ SPECIALITIES SELECTION
        for (int i = 0; i < gridLayout.getChildCount(); i++) {
            TextView specialityView = (TextView) gridLayout.getChildAt(i);
            specialityView.setOnClickListener(v -> {
                specialityView.setSelected(!specialityView.isSelected());
                String value = specialityView.getText().toString();

                if (specialityView.isSelected()) {
                    if (!selectedSpecialities.contains(value)) {
                        selectedSpecialities.add(value);
                    }
                } else {
                    selectedSpecialities.remove(value);
                }

                continueButton.setEnabled(!selectedSpecialities.isEmpty());
            });
        }

        continueButton.setEnabled(false);
        continueButton.setOnClickListener(v -> saveSpecialities());
        backButton.setOnClickListener(v -> finish());
    }

    private void saveSpecialities() {

        if (selectedSpecialities.isEmpty()) {
            Toast.makeText(
                    this,
                    "Select at least one speciality",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        // ✅ MOVE TO NEXT SCREEN IMMEDIATELY
        startActivity(new Intent(
                FarmSpecialitiesActivity.this,
                FarmPhotosActivity.class
        ));

        // ✅ SAVE TO BACKEND
        String specialitiesString =
                String.join(",", selectedSpecialities);

        ApiClient.getClient()
                .addFarmSpecialities(userId, specialitiesString)
                .enqueue(new Callback<ApiResponse>() {
                    @Override
                    public void onResponse(
                            Call<ApiResponse> call,
                            Response<ApiResponse> response
                    ) {
                        if (response.isSuccessful()
                                && response.body() != null
                                && response.body().isSuccess()) {

                            Log.i(
                                    "FarmSpecialities",
                                    "Specialities saved successfully"
                            );
                        } else {
                            Log.e(
                                    "FarmSpecialities",
                                    "Failed to save specialities"
                            );
                        }
                    }

                    @Override
                    public void onFailure(
                            Call<ApiResponse> call,
                            Throwable t
                    ) {
                        Log.e(
                                "FarmSpecialities",
                                "Network error",
                                t
                        );
                    }
                });
    }
}
