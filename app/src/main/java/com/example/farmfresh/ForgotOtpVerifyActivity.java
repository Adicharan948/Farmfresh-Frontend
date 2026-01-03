package com.example.farmfresh;

import android.content.Intent;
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

public class ForgotOtpVerifyActivity extends AppCompatActivity {

    private EditText otpInput;
    private String email;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_otp_verify);

        otpInput = findViewById(R.id.otp_input);
        Button verifyBtn = findViewById(R.id.verify_and_continue_button);
        ImageView backArrow = findViewById(R.id.back_arrow);

        email = getIntent().getStringExtra("email");

        if (email == null || email.isEmpty()) {
            toast("Session expired");
            finish();
            return;
        }

        backArrow.setOnClickListener(v -> finish());

        verifyBtn.setOnClickListener(v -> {
            String otp = otpInput.getText().toString().trim();
            if (otp.length() != 6) {
                toast("Enter 6-digit OTP");
                return;
            }
            verifyOtp(otp);
        });
    }

    private void verifyOtp(String otp) {

        ApiService apiService = ApiClient.getClient();

        apiService.verifyOtp(email, otp)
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

                        if (response.body().isSuccess()) {
                            toast("OTP verified");

                            Intent intent = new Intent(
                                    ForgotOtpVerifyActivity.this,
                                    ResetPasswordActivity.class
                            );
                            intent.putExtra("email", email);
                            startActivity(intent);
                            finish();

                        } else {
                            toast(response.body().getMessage());
                        }
                    }

                    @Override
                    public void onFailure(
                            Call<ApiResponse> call,
                            Throwable t
                    ) {
                        toast("Network error");
                    }
                });
    }

    private void toast(String msg) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
    }
}
