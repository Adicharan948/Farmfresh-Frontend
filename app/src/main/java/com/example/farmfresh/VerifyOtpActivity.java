package com.example.farmfresh;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.farmfresh.api.ApiClient;
import com.example.farmfresh.api.ApiService;
import com.example.farmfresh.model.ApiResponse;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class VerifyOtpActivity extends AppCompatActivity {

    private EditText otpInput;
    private Button verifyOtpButton;
    private String email;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_verify_otp);

        otpInput = findViewById(R.id.otp_input);
        verifyOtpButton = findViewById(R.id.verify_and_continue_button);

        email = getIntent().getStringExtra("email");

        if (email == null || email.isEmpty()) {
            toast("Session expired. Signup again.");
            finish();
            return;
        }

        verifyOtpButton.setOnClickListener(v -> verifyOtp());
    }

    private void verifyOtp() {

        String otp = otpInput.getText().toString().trim();

        if (TextUtils.isEmpty(otp) || otp.length() != 6) {
            toast("Enter valid 6-digit OTP");
            return;
        }

        verifyOtpButton.setEnabled(false);
        verifyOtpButton.setText("Verifying...");

        ApiService api = ApiClient.getClient();

        api.verifyOtp(email, otp).enqueue(new Callback<ApiResponse>() {
            @Override
            public void onResponse(
                    @NonNull Call<ApiResponse> call,
                    @NonNull Response<ApiResponse> response
            ) {

                verifyOtpButton.setEnabled(true);
                verifyOtpButton.setText("Verify & Continue");

                if (!response.isSuccessful() || response.body() == null) {
                    toast("Server error");
                    return;
                }

                ApiResponse apiResponse = response.body();

                // ✅ FIXED ACCESS
                if (apiResponse.isSuccess()) {

                    toast("OTP verified. Please login.");

                    Intent intent = new Intent(
                            VerifyOtpActivity.this,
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
            public void onFailure(
                    @NonNull Call<ApiResponse> call,
                    @NonNull Throwable t
            ) {
                verifyOtpButton.setEnabled(true);
                verifyOtpButton.setText("Verify & Continue");
                toast("Network error");
            }
        });
    }

    private void toast(String msg) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
    }
}
