package com.example.farmfresh;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.farmfresh.api.ApiClient;
import com.example.farmfresh.api.ApiService;
import com.example.farmfresh.model.ApiResponse;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ConsumerLoginActivity extends AppCompatActivity {

    private EditText emailInput, passwordInput;
    private Button loginButton;
    private TextView signUpText, forgotText;
    private ImageView backBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_consumer_login);

        emailInput = findViewById(R.id.etMobile);
        passwordInput = findViewById(R.id.etPassword);
        loginButton = findViewById(R.id.btnLogin);
        signUpText = findViewById(R.id.tvSignUp);
        forgotText = findViewById(R.id.tvForgotPassword);
        backBtn = findViewById(R.id.btnBack);

        backBtn.setOnClickListener(v -> {
            Intent i = new Intent(this, RoleActivity.class);
            i.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(i);
            finish();
        });

        signUpText.setOnClickListener(v ->
                startActivity(new Intent(
                        ConsumerLoginActivity.this,
                        ConsumerSignupActivity.class
                ))
        );

        forgotText.setOnClickListener(v ->
                startActivity(new Intent(
                        ConsumerLoginActivity.this,
                        ForgotPasswordActivity.class
                ))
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

        ApiService apiService = ApiClient.getClient();

        apiService.loginUser(email, password, "consumer")
                .enqueue(new Callback<ApiResponse>() {
                    @Override
                    public void onResponse(
                            @NonNull Call<ApiResponse> call,
                            @NonNull Response<ApiResponse> response
                    ) {
                        if (!response.isSuccessful() || response.body() == null) {
                            toast("Server error");
                            return;
                        }

                        ApiResponse res = response.body();

                        if (!res.isSuccess()) {
                            if ("Please verify your email first"
                                    .equalsIgnoreCase(res.getMessage())) {
                                handleUnverifiedEmail(email);
                            } else {
                                toast(res.getMessage());
                            }
                            return;
                        }

                        // ✅ SAVE SESSION
                        SharedPreferences prefs =
                                getSharedPreferences("FarmFreshPrefs", MODE_PRIVATE);
                        prefs.edit()
                                .putString("email", email)
                                .putString("role", "consumer")
                                .apply();

                        toast("Login successful");

                        Intent intent = new Intent(
                                ConsumerLoginActivity.this,
                                ConsumerDashboardActivity.class
                        );
                        intent.setFlags(
                                Intent.FLAG_ACTIVITY_NEW_TASK |
                                        Intent.FLAG_ACTIVITY_CLEAR_TASK
                        );
                        startActivity(intent);
                        finish();
                    }

                    @Override
                    public void onFailure(
                            @NonNull Call<ApiResponse> call,
                            @NonNull Throwable t
                    ) {
                        toast("Network error");
                    }
                });
    }

    private void handleUnverifiedEmail(String email) {
        toast("Verification required. Sending OTP...");

        ApiClient.getClient()
                .sendOtp(email)
                .enqueue(new Callback<ApiResponse>() {
                    @Override
                    public void onResponse(
                            @NonNull Call<ApiResponse> call,
                            @NonNull Response<ApiResponse> response
                    ) {
                        if (response.isSuccessful()
                                && response.body() != null
                                && response.body().isSuccess()) {

                            toast("OTP sent to your email");

                            Intent intent = new Intent(
                                    ConsumerLoginActivity.this,
                                    VerifyOtpActivity.class
                            );
                            intent.putExtra("email", email);
                            intent.putExtra("role", "consumer");
                            startActivity(intent);

                        } else {
                            toast("Failed to send OTP");
                        }
                    }

                    @Override
                    public void onFailure(
                            @NonNull Call<ApiResponse> call,
                            @NonNull Throwable t
                    ) {
                        toast("Network error while sending OTP");
                    }
                });
    }

    private void toast(String msg) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
    }
}
