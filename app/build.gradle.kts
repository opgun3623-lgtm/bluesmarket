import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.google.services)
    alias(libs.plugins.firebase.appdistribution)
    alias(libs.plugins.realm.kotlin)
    alias(libs.plugins.kotlin.serialization)
}

android {
    namespace  = "com.bluesmarket"
    compileSdk = 34

    defaultConfig {
        applicationId   = "com.bluesmarket"
        minSdk          = 26
        targetSdk       = 34
        versionCode     = 1
        versionName     = "1.0.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        manifestPlaceholders["kakaoScheme"] = "kakao487e8112130327c32d4e1c3716afaac2"
    }

    buildTypes {
        debug {
            isDebuggable = true
            configure<com.google.firebase.appdistribution.gradle.AppDistributionExtension> {
                artifactType = "APK"
                releaseNotes = "Blues Market v1.0 - 홈 대시보드 + OCR + 번역 + 검색"
                testers      = "opgun3623@gmail.com"
            }
        }
        release {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlin {
        compilerOptions { jvmTarget.set(JvmTarget.JVM_17) }
    }
    buildFeatures {
        compose     = true
        viewBinding = true
    }
}

dependencies {
    // ── AndroidX ────────────────────────────────────────────────────────────
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.lifecycle.viewmodel)
    implementation(libs.androidx.lifecycle.runtime)
    implementation(libs.androidx.lifecycle.common)
    implementation(libs.androidx.navigation.compose)
    implementation(libs.androidx.activity.compose)

    // ── Coroutines ──────────────────────────────────────────────────────────
    implementation(libs.kotlinx.coroutines.android)

    // ── Networking ──────────────────────────────────────────────────────────
    implementation(libs.okhttp)
    implementation(libs.kotlinx.serialization.json)

    // ── Firebase ────────────────────────────────────────────────────────────
    implementation(platform(libs.firebase.bom))
    implementation(libs.firebase.auth)
    implementation(libs.firebase.firestore)
    implementation(libs.firebase.storage)
    implementation(libs.firebase.messaging)
    implementation(libs.firebase.analytics)
    implementation(libs.google.auth)

    // ── 소셜 로그인 ──────────────────────────────────────────────────────────
    implementation(libs.kakao.user)
    implementation(libs.kakao.share)

    // ── ML Kit — 번역 + OCR ──────────────────────────────────────────────────
    implementation(libs.mlkit.translate)
    implementation(libs.mlkit.language.id)
    // ★ 추가: OCR 텍스트 인식 (라틴/영문)
    implementation("com.google.mlkit:text-recognition:16.0.0")
    // ★ 추가: OCR 한국어 인식
    implementation("com.google.mlkit:text-recognition-korean:16.0.0")

    // ── Realm ──────────────────────────────────────────────────────────────
    implementation(libs.realm.library.sync)

    // ── Compose BOM ─────────────────────────────────────────────────────────
    implementation(libs.coil.compose)
    implementation(platform("androidx.compose:compose-bom:2024.06.00"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material-icons-extended")  // ★ 아이콘 전체

    // ── 테스트 ──────────────────────────────────────────────────────────────
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}
