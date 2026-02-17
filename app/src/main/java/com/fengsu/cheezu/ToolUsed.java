package com.fengsu.cheezu;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ToolUsed extends AppCompatActivity {

    ImageButton bahayNiMarie;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // Apply dynamic theme before calling super.onCreate
        ThemeManager.applyTheme(this);

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tool_used);

        bahayNiMarie = findViewById(R.id.bahayNiMarie);

        bahayNiMarie.setOnClickListener(v -> {
            Intent intent = new Intent(ToolUsed.this, AboutUs.class);
            startActivity(intent);
        });
    }
}