package com.fengsu.cheezu;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AboutUs extends AppCompatActivity {

    ImageButton imageButtonGoHome;
    Button btnDescription, btnDevelopers, btnToolsUsed;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // Apply dynamic theme before calling super.onCreate
        ThemeManager.applyTheme(this);

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about_us);

        imageButtonGoHome = findViewById(R.id.imageButtonGoHome);

        imageButtonGoHome.setOnClickListener(v -> {
            Intent intent = new Intent(AboutUs.this, MainActivity.class);
            startActivity(intent);
        });

        btnDescription =findViewById(R.id.btnDescription);
        btnDescription.setOnClickListener(v -> {
            Intent intent = new Intent(AboutUs.this, Description.class);
            startActivity(intent);
        });

        btnDevelopers =findViewById(R.id.btnDevelopers);
        btnDevelopers.setOnClickListener(v -> {
            Intent intent = new Intent(AboutUs.this, Developers.class);
            startActivity(intent);
        });

        btnToolsUsed =findViewById(R.id.btnToolsUsed);
        btnToolsUsed.setOnClickListener(v -> {
            Intent intent = new Intent(AboutUs.this, ToolUsed.class);
            startActivity(intent);
        });
    }
}