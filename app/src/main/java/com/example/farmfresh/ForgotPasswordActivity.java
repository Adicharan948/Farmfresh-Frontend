package com.example.farmfresh;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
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

public class ForgotPasswordActivity extends AppCompatActivity {

    private EditText emailInput;
    private Button sendOtpBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        emailInput = findViewById(R.id.email_input);
        sendOtpBtn = findViewById(R.id.send_otp_button);
        ImageView backArrow = findViewById(R.id.back_arrow);

        backArrow.setOnClickListener(v -> finish());
        sendOtpBtn.setOnClickListener(v -> sendOtp());
    }

    private void sendOtp() {

        String email = emailInput.getText().toString().trim();

        if (TextUtils.isEmpty(email)) {
            toast("Enter registered email");
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            toast("Enter valid email address");
            return;
        }

        sendOtpBtn.setEnabled(false);

        ApiService apiService = ApiClient.getClient();
        apiService.sendOtp(email)
                .enqueue(new Callback<ApiResponse>() {
                    @Override
                    public void onResponse(
                            Call<ApiResponse> call,
                            Response<ApiResponse> response
                    ) {

                        sendOtpBtn.setEnabled(true);

                        if (!response.isSuccessful() || response.body() == null) {
                            toast("Server error. Try again.");
                            return;
                        }

                        ApiResponse apiResponse = response.body();

                        // ✅ FIXED ACCESS
                        if (apiResponse.isSuccess()) {

                            toast("OTP sent to your email");

                            Intent intent = new Intent(
                                    ForgotPasswordActivity.this,
                                    ForgotOtpVerifyActivity.class
                            );
                            intent.putExtra("email", email);
                            startActivity(intent);
                            finish();

                        } else {
                            toast(apiResponse.getMessage());
                        }
                    }

                    @Override
                    public void onFailure(Call<ApiResponse> call, Throwable t) {
                        sendOtpBtn.setEnabled(true);
                        toast("Network error: " + t.getMessage());
                    }
                });
    }

    private void toast(String msg) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
    }
}
