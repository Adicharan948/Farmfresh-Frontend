package com.example.farmfresh;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.farmfresh.api.ApiClient;
import com.example.farmfresh.api.ApiService;
import com.example.farmfresh.model.FarmProfileResponse;
import com.google.android.material.appbar.MaterialToolbar;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class EditProfileActivity extends AppCompatActivity {

    private EditText nameEditText, locationEditText,
            emailEditText, farmDescriptionEditText;

    private Button saveButton, logoutButton;
    private int userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);

        /* ================= SESSION ================= */
        SharedPreferences prefs =
                getSharedPreferences("FarmFreshPrefs", MODE_PRIVATE);

        userId = prefs.getInt("user_id", 0);

        if (userId == 0) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        /* ================= TOOLBAR ================= */
        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(
                v -> getOnBackPressedDispatcher().onBackPressed()
        );

        /* ================= VIEWS ================= */
        nameEditText = findViewById(R.id.farm_name_edit_text);
        locationEditText = findViewById(R.id.location_edit_text);
        emailEditText = findViewById(R.id.email_edit_text);
        farmDescriptionEditText =
                findViewById(R.id.farm_description_edit_text);

        saveButton = findViewById(R.id.save_button);
        logoutButton = findViewById(R.id.logout_button);

        /* ================= LOAD PROFILE ================= */
        loadFarmProfile();

        /* ================= SAVE (NEXT STEP) ================= */
        saveButton.setOnClickListener(v ->
                Toast.makeText(
                        this,
                        "Update API will be added next",
                        Toast.LENGTH_SHORT
                ).show()
        );

        /* ================= LOGOUT ================= */
        logoutButton.setOnClickListener(v -> {
            SharedPreferences.Editor editor =
                    getSharedPreferences("FarmFreshPrefs", MODE_PRIVATE)
                            .edit();

            editor.clear();
            editor.apply();

            Intent intent =
                    new Intent(EditProfileActivity.this, LoginActivity.class);
            intent.setFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK
                            | Intent.FLAG_ACTIVITY_CLEAR_TASK
            );
            startActivity(intent);
            finish();
        });
    }

    /* ================= LOAD FARM PROFILE ================= */
    private void loadFarmProfile() {

        ApiService api = ApiClient.getClient();

        api.getFarmProfile(userId)
                .enqueue(new Callback<FarmProfileResponse>() {
                    @Override
                    public void onResponse(
                            Call<FarmProfileResponse> call,
                            Response<FarmProfileResponse> response
                    ) {

                        if (!response.isSuccessful()
                                || response.body() == null) {

                            Toast.makeText(
                                    EditProfileActivity.this,
                                    "Server error",
                                    Toast.LENGTH_SHORT
                            ).show();
                            return;
                        }

                        FarmProfileResponse res = response.body();

                        if (!res.isSuccess()) {
                            Toast.makeText(
                                    EditProfileActivity.this,
                                    res.getMessage(),
                                    Toast.LENGTH_SHORT
                            ).show();
                            return;
                        }

                        FarmProfileResponse.Profile p =
                                res.getProfile();

                        // ✅ SET DATA
                        nameEditText.setText(p.getFarmName());
                        emailEditText.setText(p.getEmail());
                        locationEditText.setText(p.getLocation());
                        farmDescriptionEditText
                                .setText(p.getFarmDescription());
                    }

                    @Override
                    public void onFailure(
                            Call<FarmProfileResponse> call,
                            Throwable t
                    ) {
                        Toast.makeText(
                                EditProfileActivity.this,
                                "Network error",
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                });
    }
}
