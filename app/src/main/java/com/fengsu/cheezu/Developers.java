package com.fengsu.cheezu;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Developers extends AppCompatActivity {

    ImageButton bahayNiNiks;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // Apply dynamic theme before calling super.onCreate
        ThemeManager.applyTheme(this);

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_developers);

        bahayNiNiks = findViewById(R.id.bahayNiNiks);

        bahayNiNiks.setOnClickListener(v -> {
            Intent intent = new Intent(Developers.this, AboutUs.class);
            startActivity(intent);
        });
    }
}