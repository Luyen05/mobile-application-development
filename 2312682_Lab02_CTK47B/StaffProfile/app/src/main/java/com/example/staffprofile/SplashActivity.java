package com.example.staffprofile;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;

import java.util.Random;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Looper;
import android.view.View;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.m001_act_splash);

        // Lấy FrameLayout gốc
        View loadingLayout = findViewById(R.id.Loading);

        // Danh sách màu
        int[] colors = {
                Color.parseColor("#1E88E5"), // Blue
                Color.parseColor("#43A047"), // Green
                Color.parseColor("#8E24AA"), // Purple
                Color.parseColor("#FB8C00"), // Orange
                Color.parseColor("#00897B")  // Teal
        };

        // Random màu
        Random random = new Random();
        int randomColor = colors[random.nextInt(colors.length)];

        // Set màu nền
        loadingLayout.setBackgroundColor(randomColor);

        // Delay rồi chuyển màn
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            startActivity(new Intent(this, ProfileActivity.class));
            finish();
        }, 3000);
    }

}