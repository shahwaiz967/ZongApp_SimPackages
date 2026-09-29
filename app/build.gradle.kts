plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.ksp)
    alias(libs.plugins.hilt.android)
    alias(libs.plugins.google.gms.google.services)
    alias(libs.plugins.google.firebase.crashlytics)
}

android {
    namespace = "com.example.zongapp"
    compileSdk {
        version = release(37) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        applicationId = "com.arsalhub.simpackages"
        minSdk = 24
        targetSdk = 36
        versionCode = 2
        versionName = "2.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }
    base.archivesName.set("Zong Packages Guide${defaultConfig.versionName}")

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            optimization {
                enable = false
            }

            buildConfigField("String", "app_id", "\"ca-app-pub-1405588070801503~6156618261\"")
            buildConfigField("String", "banner_id", "\"ca-app-pub-1405588070801503/7260519209\"")
            buildConfigField(
                "String",
                "inter_id",
                "\"ca-app-pub-1405588070801503/2914080080\""
            )
            buildConfigField(
                "String",
                "advance_native_id",
                "\"ca-app-pub-1405588070801503/8980794984\""
            )
            buildConfigField("String","app_open_id","\"ca-app-pub-1405588070801503/5344802304\"")


        }
        debug {
            isMinifyEnabled = false
            isShrinkResources = false

            buildConfigField("String", "app_id", "\"ca-app-pub-3940256099942544~3347511713\"")
            buildConfigField("String", "banner_id", "\"ca-app-pub-3940256099942544/9214589741\"")
            buildConfigField(
                "String",
                "inter_id",
                "\"ca-app-pub-3940256099942544/1033173712\""
            )
            buildConfigField(
                "String",
                "advance_native_id",
                "\"ca-app-pub-3940256099942544/2247696110\""
            )
            buildConfigField("String","app_open_id","\"ca-app-pub-3940256099942544/9257395921\"")

        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        viewBinding = true
        buildConfig = true
    }
}

dependencies {
    implementation(libs.androidx.activity.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.browser)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.core.ktx)
    implementation(libs.firebase.analytics)
    implementation(libs.firebase.config)
    implementation(libs.firebase.crashlytics)
    implementation(libs.firebase.crashlytics.buildtools)
    implementation(libs.firebase.inappmessaging.display)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)

    implementation(libs.ssp.android)
    implementation(libs.sdp.android)

    implementation(libs.androidx.navigation.fragment.ktx)
    implementation(libs.androidx.navigation.ui.ktx)

    implementation(libs.speedviewlib)

    api(libs.koin.androidx.compose)

    implementation(libs.hilt.android)
    ksp(libs.hilt.compiler)

    implementation("com.google.code.gson:gson:2.13.2")

    implementation ("com.airbnb.android:lottie:+")

    implementation("com.google.android.libraries.ads.mobile.sdk:ads-mobile-sdk:1.2.1")
    implementation("com.facebook.shimmer:shimmer:0.5.0")

    implementation("androidx.lifecycle:lifecycle-process:2.10.0")
}