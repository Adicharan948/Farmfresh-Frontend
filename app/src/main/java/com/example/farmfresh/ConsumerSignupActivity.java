package com.example.farmfresh;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.farmfresh.api.ApiClient;
import com.example.farmfresh.api.ApiService;
import com.example.farmfresh.model.ApiResponse;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ConsumerSignupActivity extends AppCompatActivity {

    private EditText fullNameInput, emailInput, passwordInput, confirmPasswordInput;
    private Button createAccountButton;
    private TextView loginTextView;
    private ImageView backArrow;

    private final String role = "consumer";
    private CountDownTimer cooldownTimer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_consumer_signup);

        fullNameInput = findViewById(R.id.full_name_input);
        emailInput = findViewById(R.id.email_input);
        passwordInput = findViewById(R.id.password_input);
        confirmPasswordInput = findViewById(R.id.confirm_password_input);
        createAccountButton = findViewById(R.id.create_account_button);
        loginTextView = findViewById(R.id.already_have_account_text);
        backArrow = findViewById(R.id.back_arrow);

        backArrow.setOnClickListener(v -> finish());

        loginTextView.setOnClickListener(v ->
                startActivity(new Intent(
                        ConsumerSignupActivity.this,
                        ConsumerLoginActivity.class
                ))
        );

        createAccountButton.setOnClickListener(v -> {
            if (validateForm()) {
                createAccountButton.setEnabled(false);
                createAccountButton.setText("Please wait...");
                registerUser(
                        fullNameInput.getText().toString().trim(),
                        emailInput.getText().toString().trim(),
                        passwordInput.getText().toString().trim()
                );
            }
        });
    }

    private boolean validateForm() {
        String fullName = fullNameInput.getText().toString().trim();
        String email = emailInput.getText().toString().trim();
        String password = passwordInput.getText().toString().trim();
        String confirmPassword = confirmPasswordInput.getText().toString().trim();

        if (TextUtils.isEmpty(fullName)) {
            toast("Enter full name");
            return false;
        }

        if (!fullName.matches("[a-zA-Z ]+")) {
            toast("Name should contain only letters");
            return false;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            toast("Enter valid email");
            return false;
        }

        if (password.length() < 6) {
            toast("Password must be at least 6 characters");
            return false;
        }

        if (!password.equals(confirmPassword)) {
            toast("Passwords do not match");
            return false;
        }

        return true;
    }

    private void registerUser(String fullName, String email, String password) {

        ApiService apiService = ApiClient.getClient();

        apiService.registerUser(fullName, email, password, role)
                .enqueue(new Callback<ApiResponse>() {
                    @Override
                    public void onResponse(
                            Call<ApiResponse> call,
                            Response<ApiResponse> response
                    ) {
                        createAccountButton.setEnabled(true);
                        createAccountButton.setText("Create Account");

                        if (!response.isSuccessful() || response.body() == null) {
                            toast("Server error");
                            startCooldown();
                            return;
                        }

                        ApiResponse res = response.body();

                        if (res.isSuccess()) {
                            toast("OTP sent to your email");

                            Intent intent = new Intent(
                                    ConsumerSignupActivity.this,
                                    VerifyOtpActivity.class
                            );
                            intent.putExtra("email", email);
                            intent.putExtra("role", role);
                            startActivity(intent);
                            finish();

                        } else {
                            toast(res.getMessage());
                            startCooldown();
                        }
                    }

                    @Override
                    public void onFailure(Call<ApiResponse> call, Throwable t) {
                        createAccountButton.setEnabled(true);
                        createAccountButton.setText("Create Account");
                        toast("Network error: " + t.getMessage());
                        startCooldown();
                    }
                });
    }

    private void startCooldown() {
        createAccountButton.setEnabled(false);
        cooldownTimer = new CountDownTimer(60000, 1000) {
            public void onTick(long millisUntilFinished) {
                createAccountButton.setText(
                        "Wait " + (millisUntilFinished / 1000) + "s"
                );
            }

            public void onFinish() {
                createAccountButton.setEnabled(true);
                createAccountButton.setText("Create Account");
            }
        }.start();
    }

    private void toast(String msg) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (cooldownTimer != null) {
            cooldownTimer.cancel();
        }
    }
}
