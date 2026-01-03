package com.example.farmfresh;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // ✅ If Splash is NOT the root (recreated by system), DO NOTHING
        if (!isTaskRoot()) {
            finish();
            return;
        }

        setContentView(R.layout.activity_splash);

        // 🔹 UI
        CardView logoCard = findViewById(R.id.logoCard);
        ImageView logoIcon = findViewById(R.id.logoIcon);
        TextView title = findViewById(R.id.titleText);
        TextView tagline = findViewById(R.id.taglineText);

        // 🔹 Animations
        Animation fadeScale = AnimationUtils.loadAnimation(this, R.anim.fade_scale);
        Animation fadeUp = AnimationUtils.loadAnimation(this, R.anim.fade_up);

        logoCard.startAnimation(fadeScale);
        logoIcon.startAnimation(fadeScale);
        title.startAnimation(fadeUp);
        tagline.startAnimation(fadeUp);

        // ⏳ Delay → NORMAL ENTRY ONLY
        new Handler().postDelayed(() -> {
            startActivity(new Intent(
                    SplashActivity.this,
                    RoleActivity.class
            ));
            finish();
        }, 2500);
    }
}
