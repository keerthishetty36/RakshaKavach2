plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.kapt")
}

android {

    namespace = "com.example.rakshakavach"
    compileSdk = 34

    defaultConfig {

        applicationId = "com.example.rakshakavach"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {

        release {

            isMinifyEnabled = false
        }
    }

    compileOptions {

        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {

        jvmTarget = "17"
    }
}

dependencies {

    // CORE
    implementation(libs.androidx.core.ktx)

    // APPCOMPAT
    implementation(libs.androidx.appcompat)

    // MATERIAL
    implementation(libs.material)

    // ACTIVITY
    implementation(libs.androidx.activity)

    // CONSTRAINTLAYOUT
    implementation(libs.androidx.constraintlayout)

    // RECYCLERVIEW
    implementation("androidx.recyclerview:recyclerview:1.3.2")

    // ROOM DATABASE
    implementation(libs.androidx.room.runtime)
    implementation(libs.androidx.room.ktx)

    kapt(libs.androidx.room.compiler)

    // WORK MANAGER
    implementation("androidx.work:work-runtime-ktx:2.9.0")

    // LOTTIE
    implementation(libs.lottie)
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
    implementation("com.google.code.gson:gson:2.10.1")
}