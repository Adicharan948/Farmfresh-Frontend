package com.example.farmfresh;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class ProfileActivity extends AppCompatActivity {

    private TextView nameText, emailText, logoutButton, addressBookText, notificationsText, favoritesText;
    private Button editProfileButton;
    private BottomNavigationView bottomNavigation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        nameText = findViewById(R.id.name_text);
        emailText = findViewById(R.id.email_text);
        editProfileButton = findViewById(R.id.edit_profile_button);
        logoutButton = findViewById(R.id.logout_button);
        bottomNavigation = findViewById(R.id.bottom_navigation);
        addressBookText = findViewById(R.id.address_book_text);
        notificationsText = findViewById(R.id.notifications_text);
        favoritesText = findViewById(R.id.favorites_text);

        // Load user data
        SharedPreferences prefs = getSharedPreferences("FarmFreshPrefs", MODE_PRIVATE);
        String name = prefs.getString("name", "");
        String email = prefs.getString("email", "");

        nameText.setText(name);
        emailText.setText(email);

        editProfileButton.setOnClickListener(v -> {
            startActivity(new Intent(ProfileActivity.this, ConsumerEditProfileActivity.class));
        });

        addressBookText.setOnClickListener(v -> {
            startActivity(new Intent(ProfileActivity.this, AddressBookActivity.class));
        });

        notificationsText.setOnClickListener(v -> {
            startActivity(new Intent(ProfileActivity.this, NotificationsActivity.class));
        });

        favoritesText.setOnClickListener(v -> {
            startActivity(new Intent(ProfileActivity.this, MyFavoritesActivity.class));
        });

        logoutButton.setOnClickListener(v -> {
            // Clear session
            SharedPreferences.Editor editor = getSharedPreferences("FarmFreshPrefs", MODE_PRIVATE).edit();
            editor.clear();
            editor.apply();

            // Go to login
            Intent intent = new Intent(ProfileActivity.this, ConsumerLoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });

        bottomNavigation.setSelectedItemId(R.id.action_profile);
        bottomNavigation.setOnItemSelectedListener(item -> {
            if (item.getItemId() == R.id.action_home) {
                startActivity(new Intent(this, ConsumerDashboardActivity.class)
                    .addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT | Intent.FLAG_ACTIVITY_NO_ANIMATION));
                return true;
            }
            return false;
        });
    }
}
