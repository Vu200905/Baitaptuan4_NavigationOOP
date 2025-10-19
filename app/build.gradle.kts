plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    // Plugin quan trọng cho Jetpack Compose
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "com.example.uthonboarding" // Sửa lại cho đúng package name của bạn
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.uthonboarding"
        minSdk = 26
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
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }
    buildFeatures {
        // Bật tính năng Compose
        compose = true
    }
    composeOptions {
        // Khai báo phiên bản trình biên dịch
        kotlinCompilerExtensionVersion = "1.5.1"
    }
}

dependencies {
    // Khai báo thư viện trực tiếp, không dùng libs.versions.toml để tránh lỗi
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.3")
    implementation("androidx.activity:activity-compose:1.9.0")
    implementation(platform("androidx.compose:compose-bom:2024.06.00"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")

    // Thư viện Navigation cho Compose
    implementation("androidx.navigation:navigation-compose:2.7.7")

    // Các thư viện cho testing
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.2.1")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.6.1")
    androidTestImplementation(platform("androidx.compose:compose-bom:2024.06.00"))
    androidTestImplementation("androidx.compose.ui:ui-test-junit4")
    debugImplementation("androidx.compose.ui:ui-tooling")
    debugImplementation("androidx.compose.ui:ui-test-manifest")
}
