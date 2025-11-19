plugins {
    // CAMBIA ESTA LÍNEA:
    // alias(libs.plugins.android.application)
    // POR ESTA:
    id("com.android.application")
}

android {
    namespace = "com.example.prueba3"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.prueba3"
        minSdk = 24
        // CAMBIA ESTA LÍNEA:
        // targetSdk = 35
        // POR ESTA:
        targetSdk = 36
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

    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}