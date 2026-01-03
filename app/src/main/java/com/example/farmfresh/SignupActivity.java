package com.example.farmfresh;

import android.content.Intent;
import android.os.Bundle;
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

public class SignupActivity extends AppCompatActivity {

    private EditText fullNameInput, emailInput, passwordInput, confirmPasswordInput;
    private Button createAccountButton;
    private TextView loginText;
    private ImageView backArrow;
    private String role = "farmer";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        if (getIntent().hasExtra("role")) {
            role = getIntent().getStringExtra("role");
        }

        fullNameInput = findViewById(R.id.full_name_input);
        emailInput = findViewById(R.id.email_input);
        passwordInput = findViewById(R.id.password_input);
        confirmPasswordInput = findViewById(R.id.confirm_password_input);
        createAccountButton = findViewById(R.id.create_account_button);
        loginText = findViewById(R.id.already_have_account);
        backArrow = findViewById(R.id.back_arrow);

        backArrow.setOnClickListener(v -> finish());

        loginText.setOnClickListener(v -> {
            Intent intent = new Intent(SignupActivity.this, LoginActivity.class);
            intent.putExtra("role", role);
            startActivity(intent);
            finish();
        });

        createAccountButton.setOnClickListener(v -> {
            if (validateForm()) {
                createAccountButton.setEnabled(false);
                createAccountButton.setText("Creating...");
                signupUser();
            }
        });
    }

    private boolean validateForm() {
        String name = fullNameInput.getText().toString().trim();
        String email = emailInput.getText().toString().trim();
        String password = passwordInput.getText().toString().trim();
        String confirmPassword = confirmPasswordInput.getText().toString().trim();

        if (TextUtils.isEmpty(name)) {
            toast("Enter full name");
            return false;
        }

        if (!name.matches("[a-zA-Z ]+")) {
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

    private void signupUser() {

        String name = fullNameInput.getText().toString().trim();
        String email = emailInput.getText().toString().trim();
        String password = passwordInput.getText().toString().trim();

        ApiService apiService = ApiClient.getClient();

        apiService.registerUser(name, email, password, role)
                .enqueue(new Callback<ApiResponse>() {
                    @Override
                    public void onResponse(
                            Call<ApiResponse> call,
                            Response<ApiResponse> response
                    ) {

                        if (!response.isSuccessful() || response.body() == null) {
                            resetButton();
                            toast("Server error");
                            return;
                        }

                        ApiResponse apiResponse = response.body();

                        // ✅ FIXED ACCESS
                        if (!apiResponse.isSuccess()) {
                            resetButton();
                            toast(apiResponse.getMessage());
                            return;
                        }

                        toast("OTP sent to email");

                        Intent intent = new Intent(
                                SignupActivity.this,
                                VerifyOtpActivity.class
                        );
                        intent.putExtra("email", email);
                        intent.putExtra("role", role);
                        startActivity(intent);
                        finish();
                    }

                    @Override
                    public void onFailure(Call<ApiResponse> call, Throwable t) {
                        resetButton();
                        toast("Network error: " + t.getMessage());
                    }
                });
    }

    private void resetButton() {
        createAccountButton.setEnabled(true);
        createAccountButton.setText("Create Account");
    }

    private void toast(String msg) {
        Toast.makeText(this, msg, Toast.LENGTH_LONG).show();
    }
}
