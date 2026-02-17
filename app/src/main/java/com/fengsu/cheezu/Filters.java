package com.fengsu.cheezu;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;

import java.io.File;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

import jp.co.cyberagent.android.gpuimage.GPUImage;
import jp.co.cyberagent.android.gpuimage.filter.GPUImageColorInvertFilter;
import jp.co.cyberagent.android.gpuimage.filter.GPUImageFilter;
import jp.co.cyberagent.android.gpuimage.filter.GPUImageGaussianBlurFilter;
import jp.co.cyberagent.android.gpuimage.filter.GPUImageGrayscaleFilter;
import jp.co.cyberagent.android.gpuimage.filter.GPUImageSepiaToneFilter;
import jp.co.cyberagent.android.gpuimage.filter.GPUImageSketchFilter;
import jp.co.cyberagent.android.gpuimage.filter.GPUImageToonFilter;

public class Filters extends AppCompatActivity {

    ImageView imageView;
    Button btnGrayscale, btnSepia, btnSketch, btnInvert, btnBlur, btnSaveFiltered, btnGoBack, btnCartoon;
    Bitmap filteredBitmap;
    GPUImage gpuImage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // Apply dynamic theme before calling super.onCreate
        ThemeManager.applyTheme(this);

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_filters);

        imageView = findViewById(R.id.imageViewFilter);
        btnGrayscale = findViewById(R.id.btnGrayscaleFilter);
        btnSepia = findViewById(R.id.btnSepiaFilter);
        btnSketch = findViewById(R.id.btnSketchFilter);
        btnInvert = findViewById(R.id.btnInvertFilter);
        btnBlur = findViewById(R.id.btnBlurFilter);
        btnSaveFiltered = findViewById(R.id.btnSaveFilterImage);
        btnCartoon = findViewById(R.id.btnCartoonFilter);
        btnGoBack = findViewById(R.id.btnGoBack);

        gpuImage = new GPUImage(this);
        gpuImage.setScaleType(GPUImage.ScaleType.CENTER_INSIDE);

        String imageUriString = getIntent().getStringExtra("galleryImageUri");
        String photoPath = getIntent().getStringExtra("photoPath");

        if (imageUriString != null) {
            Uri imageUri = Uri.parse(imageUriString);
            Glide.with(this).load(imageUri).into(imageView);
            gpuImage.setImage(imageUri);
        } else if (photoPath != null) {
            File photoFile = new File(photoPath);
            Glide.with(this).load(photoFile).into(imageView);
            gpuImage.setImage(photoFile);
        } else {
            Toast.makeText(this, "Image not found", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // Filter buttons
        btnGrayscale.setOnClickListener(v -> applyFilter(new GPUImageGrayscaleFilter()));
        btnSepia.setOnClickListener(v -> applyFilter(new GPUImageSepiaToneFilter()));
        btnSketch.setOnClickListener(v -> applyFilter(new GPUImageSketchFilter()));
        btnInvert.setOnClickListener(v -> applyFilter(new GPUImageColorInvertFilter()));
        btnBlur.setOnClickListener(v -> applyFilter(new GPUImageGaussianBlurFilter()));
        btnCartoon.setOnClickListener(v -> applyFilter(new GPUImageToonFilter()));

        btnSaveFiltered.setOnClickListener(v -> saveFilteredImage());
        btnGoBack.setOnClickListener(v -> finish());
    }

    private void applyFilter(GPUImageFilter filter) {
        try {
            gpuImage.setFilter(filter);
            // Requesting the bitmap from GPUImage. 
            // This is the step that applies the filter and returns the result.
            filteredBitmap = gpuImage.getBitmapWithFilterApplied();
            
            if (filteredBitmap != null) {
                imageView.setImageBitmap(filteredBitmap);
            } else {
                Toast.makeText(this, "Error applying filter", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            Log.e("Filters", "Filter application failed", e);
            Toast.makeText(this, "Filter processing failed", Toast.LENGTH_SHORT).show();
        }
    }

    private void saveFilteredImage() {
        if (filteredBitmap == null) {
            Toast.makeText(this, "Please apply a filter first", Toast.LENGTH_SHORT).show();
            return;
        }

        ContentValues values = new ContentValues();
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date());
        values.put(MediaStore.Images.Media.DISPLAY_NAME, "Filtered_" + timeStamp + ".jpg");
        values.put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg");
        values.put(MediaStore.Images.Media.RELATIVE_PATH, "Pictures/Cheezu");

        ContentResolver resolver = getContentResolver();
        Uri uri = resolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values);

        if (uri != null) {
            try (OutputStream outStream = resolver.openOutputStream(uri)) {
                filteredBitmap.compress(Bitmap.CompressFormat.JPEG, 100, outStream);
                Toast.makeText(this, "Filtered image saved", Toast.LENGTH_SHORT).show();
            } catch (Exception e) {
                Log.e("Filters", "Failed to save image", e);
                Toast.makeText(this, "Failed to save filtered image", Toast.LENGTH_SHORT).show();
            }
        }
    }
}
