package com.example.farmfresh;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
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

public class ResetPasswordActivity extends AppCompatActivity {

    private EditText newPasswordInput, confirmPasswordInput;
    private Button resetBtn;
    private String email;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reset_password);

        newPasswordInput = findViewById(R.id.new_password_input);
        confirmPasswordInput = findViewById(R.id.confirm_password_input);
        resetBtn = findViewById(R.id.reset_password_button);
        ImageView backArrow = findViewById(R.id.back_arrow);

        email = getIntent().getStringExtra("email");

        if (email == null || email.isEmpty()) {
            toast("Session expired. Please try again.");
            finish();
            return;
        }

        backArrow.setOnClickListener(v -> finish());
        resetBtn.setOnClickListener(v -> resetPassword());
    }

    private void resetPassword() {

        String newPass = newPasswordInput.getText().toString().trim();
        String confirmPass = confirmPasswordInput.getText().toString().trim();

        if (TextUtils.isEmpty(newPass) || TextUtils.isEmpty(confirmPass)) {
            toast("Enter all fields");
            return;
        }

        if (newPass.length() < 6) {
            toast("Password must be at least 6 characters");
            return;
        }

        if (!newPass.equals(confirmPass)) {
            toast("Passwords do not match");
            return;
        }

        resetBtn.setEnabled(false);

        ApiService apiService = ApiClient.getClient();
        apiService.resetPassword(email, newPass)
                .enqueue(new Callback<ApiResponse>() {
                    @Override
                    public void onResponse(
                            Call<ApiResponse> call,
                            Response<ApiResponse> response
                    ) {

                        resetBtn.setEnabled(true);

                        if (!response.isSuccessful() || response.body() == null) {
                            toast("Server error. Try again.");
                            return;
                        }

                        ApiResponse apiResponse = response.body();

                        // ✅ FIXED ACCESS
                        if (apiResponse.isSuccess()) {
                            toast("Password updated successfully");

                            Intent intent = new Intent(
                                    ResetPasswordActivity.this,
                                    LoginActivity.class
                            );
                            intent.setFlags(
                                    Intent.FLAG_ACTIVITY_NEW_TASK |
                                            Intent.FLAG_ACTIVITY_CLEAR_TASK
                            );
                            startActivity(intent);
                            finish();

                        } else {
                            toast(apiResponse.getMessage());
                        }
                    }

                    @Override
                    public void onFailure(Call<ApiResponse> call, Throwable t) {
                        resetBtn.setEnabled(true);
                        toast("Network error: " + t.getMessage());
                    }
                });
    }

    private void toast(String msg) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
    }
}
