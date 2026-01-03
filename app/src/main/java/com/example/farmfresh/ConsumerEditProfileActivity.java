package com.example.farmfresh;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.appbar.MaterialToolbar;

public class ConsumerEditProfileActivity extends AppCompatActivity {

    private EditText nameEditText, emailEditText, locationEditText;
    private Button saveButton;
    private FrameLayout changePhotoLayout;
    private TextView changePhotoText;
    private LinearLayout deleteAccountLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_consumer_edit_profile);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> getOnBackPressedDispatcher().onBackPressed());

        nameEditText = findViewById(R.id.name_edit_text);
        emailEditText = findViewById(R.id.email_edit_text);
        locationEditText = findViewById(R.id.location_edit_text);
        saveButton = findViewById(R.id.save_button);
        changePhotoLayout = findViewById(R.id.change_photo_layout);
        changePhotoText = findViewById(R.id.change_photo_text);
        deleteAccountLayout = findViewById(R.id.delete_account_layout);


        SharedPreferences prefs = getSharedPreferences("FarmFreshPrefs", MODE_PRIVATE);
        nameEditText.setText(prefs.getString("name", ""));
        emailEditText.setText(prefs.getString("email", ""));
        locationEditText.setText(prefs.getString("location", ""));

        saveButton.setOnClickListener(v -> {
            SharedPreferences.Editor editor = getSharedPreferences("FarmFreshPrefs", MODE_PRIVATE).edit();
            editor.putString("name", nameEditText.getText().toString());
            editor.putString("email", emailEditText.getText().toString());
            editor.putString("location", locationEditText.getText().toString());
            editor.apply();
            Toast.makeText(this, "Changes saved", Toast.LENGTH_SHORT).show();
            finish();
        });

        changePhotoLayout.setOnClickListener(v -> {
            // TODO: Handle change photo
            Toast.makeText(this, "Change photo clicked", Toast.LENGTH_SHORT).show();
        });

        changePhotoText.setOnClickListener(v -> {
            // TODO: Handle change photo
            Toast.makeText(this, "Change photo clicked", Toast.LENGTH_SHORT).show();
        });

        deleteAccountLayout.setOnClickListener(v -> {
            // TODO: Handle delete account
            Toast.makeText(this, "Delete account clicked", Toast.LENGTH_SHORT).show();
        });

    }
}
