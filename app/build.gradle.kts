import java.io.File
import java.util.Base64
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

    // Configuration de la signature JKS depuis GitHub Secrets
    signingConfigs {
        create("release") {
            val keystoreBase64 =
                System.getenv("RELEASE_KEYSTORE_BASE64")

            if (!keystoreBase64.isNullOrBlank()) {
                val keystoreBytes =
                    Base64.getDecoder().decode(keystoreBase64)

                val keystoreFile = File(
                    layout.buildDirectory.get().asFile,
                    "secure/release-keystore.jks"
                )

                keystoreFile.parentFile.mkdirs()
                keystoreFile.writeBytes(keystoreBytes)

                storeFile = keystoreFile
            }

            storePassword =
                System.getenv("RELEASE_STORE_PASSWORD") ?: ""

            keyAlias =
                System.getenv("RELEASE_KEY_ALIAS") ?: ""

            keyPassword =
                System.getenv("RELEASE_KEY_PASSWORD") ?: ""
        }
    }

    buildTypes {

        // PRODUCTION : AAB signé avec JKS
        release {
            isMinifyEnabled = false

            signingConfig = signingConfigs.getByName("release")

            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }

        // RECETTE : APK de test
        create("recette") {
            isDebuggable = true

            applicationIdSuffix = ".recette"
            versionNameSuffix = "-recette"

            isMinifyEnabled = false

            signingConfig = signingConfigs.getByName("debug")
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
