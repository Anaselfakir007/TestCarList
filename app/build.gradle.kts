
plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.carlist.capgemini"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.carlist.capgemini"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner =
            "androidx.test.runner.AndroidJUnitRunner"
    }

    // Configuration de la signature JKS
    signingConfigs {
        create("release") {
            val keystorePath =
                System.getenv("RELEASE_STORE_FILE")

            if (!keystorePath.isNullOrBlank()) {
                storeFile = file(keystorePath)
            }

            storePassword =
                System.getenv("RELEASE_STORE_PASSWORD")

            keyAlias =
                System.getenv("RELEASE_KEY_ALIAS")

            keyPassword =
                System.getenv("RELEASE_KEY_PASSWORD")
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false

            // Signature avec la clé JKS
            signingConfig = signingConfigs.getByName("release")

            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }

        create("recette") {
            isDebuggable = true

            applicationIdSuffix = ".recette"
            versionNameSuffix = "-recette"

            isMinifyEnabled = false

            // Signature debug par défaut
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    kotlinOptions {
        jvmTarget = "11"
    }

    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)

    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.material3)
    implementation(libs.androidx.ui.tooling.preview)
    debugImplementation(libs.androidx.ui.tooling)

    implementation(libs.retrofit)
    implementation(libs.retrofit.gson)
    implementation(libs.coroutines)

    implementation(libs.coil.compose)
    implementation(libs.accompanist.swiperefresh)
    implementation(libs.material)

    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)

    testImplementation(libs.junit)
    testImplementation(libs.turbine)
    testImplementation(libs.coroutines.test)
    testImplementation(libs.mockk)

    debugImplementation(libs.androidx.ui.test.manifest)
}
