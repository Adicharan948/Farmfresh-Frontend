package com.example.farmfresh;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import com.example.farmfresh.api.ApiClient;
import com.example.farmfresh.api.ApiService;
import com.example.farmfresh.model.ApiResponse;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginActivity extends AppCompatActivity {

    private EditText emailInput, passwordInput;
    private Button loginButton;
    private TextView signUpText, forgotText;
    private ImageView backBtn;

    private String role = "farmer"; // default

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // ✅ GET ROLE IF PASSED
        if (getIntent().hasExtra("role")) {
            role = getIntent().getStringExtra("role");
        }

        emailInput = findViewById(R.id.etMobile);
        passwordInput = findViewById(R.id.etPassword);
        loginButton = findViewById(R.id.btnLogin);
        signUpText = findViewById(R.id.tvSignUp);
        forgotText = findViewById(R.id.tvForgotPassword);
        backBtn = findViewById(R.id.btnBack);

        backBtn.setOnClickListener(v -> {
            startActivity(new Intent(this, RoleActivity.class));
            finish();
        });

        signUpText.setOnClickListener(v ->
                startActivity(new Intent(this, SignupActivity.class))
        );

        forgotText.setOnClickListener(v ->
                startActivity(new Intent(this, ForgotPasswordActivity.class))
        );

        loginButton.setOnClickListener(v -> loginUser());
    }

    private void loginUser() {

        String email = emailInput.getText().toString().trim();
        String password = passwordInput.getText().toString().trim();

        if (TextUtils.isEmpty(email) || TextUtils.isEmpty(password)) {
            toast("Enter email and password");
            return;
        }

        ApiService api = ApiClient.getClient();
        api.loginUser(email, password, role)
                .enqueue(new Callback<ApiResponse>() {
                    @Override
                    public void onResponse(
                            Call<ApiResponse> call,
                            Response<ApiResponse> response
                    ) {

                        if (!response.isSuccessful() || response.body() == null) {
                            toast("Server error");
                            return;
                        }

                        ApiResponse res = response.body();

                        // ✅ FIXED ACCESS (GETTERS ONLY)
                        if (!res.isSuccess() || res.getUserId() <= 0) {
                            toast(res.getMessage());
                            return;
                        }

                        // ✅ SAVE SESSION
                        SharedPreferences prefs =
                                getSharedPreferences("FarmFreshPrefs", MODE_PRIVATE);

                        prefs.edit()
                                .putInt("user_id", res.getUserId())
                                .putString("email", email)
                                .putString("role", res.getRole())
                                .putBoolean("isLoggedIn", true)
                                .apply();

                        boolean isSetupComplete =
                                prefs.getBoolean("isFarmerSetupComplete_" + res.getUserId(), false);

                        Intent intent;

                        if ("farmer".equalsIgnoreCase(res.getRole())) {
                            intent = isSetupComplete
                                    ? new Intent(LoginActivity.this,
                                    FarmerDashboardActivity.class)
                                    : new Intent(LoginActivity.this,
                                    FarmDetailsActivity.class);
                        } else {
                            intent = new Intent(LoginActivity.this,
                                    ConsumerDashboardActivity.class);
                        }

                        intent.setFlags(
                                Intent.FLAG_ACTIVITY_NEW_TASK |
                                        Intent.FLAG_ACTIVITY_CLEAR_TASK
                        );
                        startActivity(intent);
                        finish();
                    }

                    @Override
                    public void onFailure(Call<ApiResponse> call, Throwable t) {
                        toast("Network error");
                    }
                });
    }

    private void toast(String msg) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
    }
}
