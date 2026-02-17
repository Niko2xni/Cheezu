plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.fengsu.cheezu"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.fengsu.cheezu"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    // AndroidX core libraries
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)

    // Testing libraries
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)

    // Image loading and processing
    implementation(libs.glide)
    annotationProcessor(libs.glide.compiler)

    implementation("jp.co.cyberagent.android:gpuimage:2.1.0")

    val camerax_version = "1.5.0-beta01"
    val mlkit_hands_version = "17.0.1"

    // CameraX dependencies
    implementation("androidx.camera:camera-core:$camerax_version")
    implementation("androidx.camera:camera-camera2:$camerax_version")
    implementation("androidx.camera:camera-lifecycle:$camerax_version")
    implementation("androidx.camera:camera-video:$camerax_version")
    implementation("androidx.camera:camera-view:$camerax_version")
    implementation("androidx.camera:camera-mlkit-vision:$camerax_version")
    implementation("androidx.camera:camera-extensions:$camerax_version")

    // Guava needed for CameraX's ListenableFuture
    implementation("com.google.guava:guava:31.1-android")
}


