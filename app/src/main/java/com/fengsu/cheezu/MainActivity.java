package com.fengsu.cheezu;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.ImageButton;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    ImageButton imageButtonCamera, imageButtonGallery, imageButtonSettings, imageButtonAbout;
    private static final int REQUEST_IMAGE_PICK = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // Apply dynamic theme before calling super.onCreate
        ThemeManager.applyTheme(this);

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        imageButtonCamera = findViewById(R.id.imageButtonCamera);
        imageButtonGallery = findViewById(R.id.imageButtonGallery);
        imageButtonSettings = findViewById(R.id.imageButtonSettings);
        imageButtonAbout = findViewById(R.id.imageButtonAbout);

        // Change icons based on theme
        int theme = ThemeManager.getThemePref(this);
        switch (theme) {
            case ThemeManager.THEME_FUN:
                imageButtonCamera.setImageResource(R.drawable.camerafun);
                imageButtonGallery.setImageResource(R.drawable.galleryfun);
                imageButtonSettings.setImageResource(R.drawable.settingsfun);
                break;
            case ThemeManager.THEME_MINIMALISTIC:
                imageButtonCamera.setImageResource(R.drawable.cameramini);
                imageButtonGallery.setImageResource(R.drawable.gallerymini);
                imageButtonSettings.setImageResource(R.drawable.settingmini);
                break;
        }

        imageButtonGallery.setOnClickListener(v -> openGallery());

        imageButtonCamera.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, Camerax.class);
            startActivity(intent);
        });

        imageButtonAbout.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AboutUs.class);
            startActivity(intent);
        });

        imageButtonSettings.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, Settings.class);
            startActivity(intent);
        });
    }

    private void openGallery() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        intent.setType("image/*");
        startActivityForResult(intent, REQUEST_IMAGE_PICK);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_IMAGE_PICK && resultCode == RESULT_OK && data != null) {
            Uri selectedImageUri = data.getData();
            if (selectedImageUri != null) {
                Intent intent = new Intent(MainActivity.this, Filters.class);
                intent.putExtra("galleryImageUri", selectedImageUri.toString());
                startActivity(intent);
            }
        }
    }
}
