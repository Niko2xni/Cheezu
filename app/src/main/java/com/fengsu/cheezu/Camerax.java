package com.fengsu.cheezu;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.Bundle;
import android.speech.RecognitionListener;
import android.speech.RecognizerIntent;
import android.speech.SpeechRecognizer;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.Preview;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.camera.view.PreviewView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.bumptech.glide.Glide;
import com.google.common.util.concurrent.ListenableFuture;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Camerax extends AppCompatActivity {

    private Button flipBtn;
    private boolean isBackCamera = true;
    private ImageButton imageButtonReturn;
    private PreviewView previewView;
    private ImageView imagePreview;
    private Button captureBtn, retakeBtn, btnReturn, btnApplyFilter;

    private ImageCapture imageCapture;
    private ExecutorService cameraExecutor;
    private File outputFile;

    private SpeechRecognizer speechRecognizer;

    private static final int REQUEST_CODE_PERMISSIONS = 10;
    private static final String[] REQUIRED_PERMISSIONS = new String[] {
            Manifest.permission.CAMERA,
            Manifest.permission.RECORD_AUDIO
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        // Apply dynamic theme before calling super.onCreate
        ThemeManager.applyTheme(this);

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_camerax);

        previewView = findViewById(R.id.previewView);
        imagePreview = findViewById(R.id.imagePreview);
        captureBtn = findViewById(R.id.captureBtn);
        retakeBtn = findViewById(R.id.retakeBtn);
        flipBtn = findViewById(R.id.flipBtn);
        imageButtonReturn = findViewById(R.id.imageButtonReturn);
        btnApplyFilter = findViewById(R.id.btnApplyFilter);

        cameraExecutor = Executors.newSingleThreadExecutor();

        if (allPermissionsGranted()) {
            startCamera();
            startVoiceRecognition();
        } else {
            ActivityCompat.requestPermissions(this, REQUIRED_PERMISSIONS, REQUEST_CODE_PERMISSIONS);
        }

        captureBtn.setOnClickListener(v -> {
            takePhoto();
            flipBtn.setVisibility(View.GONE);
        });

        retakeBtn.setOnClickListener(v -> {
            imagePreview.setVisibility(View.GONE);
            retakeBtn.setVisibility(View.GONE);
            captureBtn.setVisibility(View.VISIBLE);
            previewView.setVisibility(View.VISIBLE);
            btnApplyFilter.setVisibility(View.VISIBLE);
            flipBtn.setVisibility(View.VISIBLE);
        });

        flipBtn.setOnClickListener(v -> {
            isBackCamera = !isBackCamera;
            startCamera();
        });

        imageButtonReturn.setOnClickListener(v -> finish());

        btnApplyFilter.setOnClickListener(v -> {
            if (outputFile != null && outputFile.exists()) {
                Intent intent = new Intent(Camerax.this, Filters.class);
                intent.putExtra("photoPath", outputFile.getAbsolutePath());
                startActivity(intent);
            } else {
                Toast.makeText(Camerax.this, "No photo to edit", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void startVoiceRecognition() {
        speechRecognizer = SpeechRecognizer.createSpeechRecognizer(this);
        Intent intent = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE, Locale.getDefault());

        speechRecognizer.setRecognitionListener(new RecognitionListener() {
            @Override public void onReadyForSpeech(Bundle params) {}
            @Override public void onBeginningOfSpeech() {}
            @Override public void onRmsChanged(float rmsdB) {}
            @Override public void onBufferReceived(byte[] buffer) {}
            @Override public void onEndOfSpeech() {}
            @Override public void onPartialResults(Bundle partialResults) {}
            @Override public void onEvent(int eventType, Bundle params) {}

            @Override
            public void onResults(Bundle results) {
                ArrayList<String> matches = results.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION);
                if (matches != null) {
                    for (String command : matches) {
                        command = command.toLowerCase();
                        if (command.contains("back burner") || command.contains("cheese")) {
                            takePhoto();
                        }
                    }
                }
                // Restart listening after result
                speechRecognizer.startListening(intent);
            }

            @Override
            public void onError(int error) {
                // Restart listening on error
                speechRecognizer.startListening(intent);
            }
        });

        speechRecognizer.startListening(intent);
    }

    private void startCamera() {
        ListenableFuture<ProcessCameraProvider> cameraProviderFuture = ProcessCameraProvider.getInstance(this);

        cameraProviderFuture.addListener(() -> {
            try {
                ProcessCameraProvider cameraProvider = cameraProviderFuture.get();

                Preview preview = new Preview.Builder().build();
                preview.setSurfaceProvider(previewView.getSurfaceProvider());

                imageCapture = new ImageCapture.Builder().build();

                CameraSelector cameraSelector = isBackCamera
                        ? CameraSelector.DEFAULT_BACK_CAMERA
                        : CameraSelector.DEFAULT_FRONT_CAMERA;

                cameraProvider.unbindAll();
                cameraProvider.bindToLifecycle(
                        this, cameraSelector, preview, imageCapture
                );

            } catch (Exception e) {
                Log.e("CameraX", "Camera start failed", e);
            }
        }, ContextCompat.getMainExecutor(this));
    }

    private void takePhoto() {
        if (imageCapture == null) return;

        File photoFile = new File(
                getExternalCacheDir(),
                new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss-SSS", Locale.US).format(System.currentTimeMillis()) + ".jpg"
        );
        outputFile = photoFile;

        ImageCapture.OutputFileOptions outputOptions = new ImageCapture.OutputFileOptions.Builder(photoFile).build();

        imageCapture.takePicture(
                outputOptions,
                cameraExecutor,
                new ImageCapture.OnImageSavedCallback() {
                    @Override
                    public void onImageSaved(@NonNull ImageCapture.OutputFileResults output) {
                        runOnUiThread(() -> {
                            previewView.setVisibility(View.GONE);
                            captureBtn.setVisibility(View.GONE);
                            imagePreview.setVisibility(View.VISIBLE);
                            retakeBtn.setVisibility(View.VISIBLE);
                            btnApplyFilter.setVisibility(View.VISIBLE);

                            // Use Glide to load the image. It handles high resolution, 
                            // memory management, and orientation metadata automatically.
                            if (!isBackCamera) {
                                imagePreview.setScaleX(-1f); // Mirror the preview for front camera
                            } else {
                                imagePreview.setScaleX(1f); // Reset scale for rear camera
                            }

                            Glide.with(Camerax.this)
                                    .load(photoFile)
                                    .into(imagePreview);
                        });
                    }

                    @Override
                    public void onError(@NonNull ImageCaptureException exception) {
                        Log.e("CameraX", "Photo capture failed: " + exception.getMessage(), exception);
                    }
                }
        );
    }

    private boolean allPermissionsGranted() {
        for (String permission : REQUIRED_PERMISSIONS) {
            if (ContextCompat.checkSelfPermission(getBaseContext(), permission) != PackageManager.PERMISSION_GRANTED) {
                return false;
            }
        }
        return true;
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (speechRecognizer != null) {
            speechRecognizer.destroy();
        }
        cameraExecutor.shutdown();
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQUEST_CODE_PERMISSIONS) {
            if (allPermissionsGranted()) {
                startCamera();
                startVoiceRecognition();
            } else {
                finish();
            }
        }
    }
}
