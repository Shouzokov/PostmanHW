plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
}

android {
    namespace = "com.example.postmanhw"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.postmanhw"
        minSdk = 28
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
    kotlinOptions {
        jvmTarget = "11"
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)

    // 1. Сеть
    implementation("com.squareup.retrofit2:retrofit:3.8.0")
    implementation("com.squareup.okhttp3:okhttp:5.3.2")
    implementation("com.squareup.okhttp3:logging-interceptor: 5.3.2")

// 2. Сериализация (JSON → Kotlin)
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.9.8")
    implementation("com.squareup.retrofit2:converter-kotlinx-serialization:3.0.0")

// 3. Koin (01)
    implementation("io.insert-koin:koin-android: 4.1.1")
    
// 4. Соі (Картинки)
    implementation("io.coil-kt.coil:coil:3.3.8")
    implementation("io.coil-kt.coil3:coil-network-okhttp:3.3.0")

}