plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
}

android {
    namespace = "com.example.lab_week_11_a"
    // Menurunkan compileSdk ke versi stabil yang lebih umum digunakan
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.lab_week_11_a"
        minSdk = 24
        // Menyesuaikan targetSdk dengan compileSdk
        targetSdk = 34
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
        sourceCompatibility = JavaVersion.VERSION_1_8 // Diubah ke versi yang lebih umum
        targetCompatibility = JavaVersion.VERSION_1_8 // Diubah ke versi yang lebih umum
    }
    kotlinOptions {
        jvmTarget = "1.8" // Diubah ke versi yang lebih umum
    }
}

dependencies {
    // Menggunakan versi library yang stabil dan telah teruji kompatibilitasnya
    implementation("androidx.core:core-ktx:1.9.0")
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("com.google.android.material:material:1.11.0")
    // Menggunakan 'activity-ktx' yang sudah mencakup 'activity' biasa
    implementation("androidx.activity:activity-ktx:1.8.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")

    // Dependensi untuk ViewModel dan LiveData (versi Anda sudah baik)
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.6.2")
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.6.2")

    // Dependensi untuk DataStore (pastikan tidak ada spasi di awal)
    implementation("androidx.datastore:datastore-preferences:1.0.0")

    // Dependensi untuk testing
    testImplementation(libs.junit) // Dibiarkan jika Anda menggunakan version catalog untuk ini
    androidTestImplementation(libs.androidx.junit) // Dibiarkan jika Anda menggunakan version catalog untuk ini
    androidTestImplementation(libs.androidx.espresso.core) // Dibiarkan jika Anda menggunakan version catalog untuk ini
}
