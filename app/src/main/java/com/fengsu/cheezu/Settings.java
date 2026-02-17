package com.fengsu.cheezu;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class Settings extends AppCompatActivity {

    Button btnMin, btnFun, btnMenu;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // ✅ Apply the selected theme before setting the content view
        ThemeManager.applyTheme(this);

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        // 🎯 Initialize buttons
        btnMin = findViewById(R.id.btnMinimalistic);
        btnFun = findViewById(R.id.btnFun);
        btnMenu = findViewById(R.id.btnMenu);

        // 🔁 Handle theme changes
        btnFun.setOnClickListener((View v) -> {
            saveThemeChoice(ThemeManager.THEME_FUN);
        });

        btnMin.setOnClickListener((View v) -> {
            saveThemeChoice(ThemeManager.THEME_MINIMALISTIC);
        });


        // ⬅️ Return to menu
        btnMenu.setOnClickListener(v -> finish());
    }

    // 🔄 Save selected theme and restart app to apply it
    private void saveThemeChoice(int theme) {
        ThemeManager.setThemePref(this, theme);

        Intent intent = new Intent(getApplicationContext(), MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);

        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        finish();
    }
}
