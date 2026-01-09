plugins {
    id("com.android.application")
    id("kotlin-android")
}

android {
    namespace = "com.infoactiva.infoactiva_app"
    compileSdk = 33

    defaultConfig {
        applicationId = "com.infoactiva.infoactiva_app"
        minSdk = 21
        targetSdk = 33
        versionCode = 1
        versionName = "1.0"
    }

    signingConfigs {
        create("release") {
            keyAlias "infoactiva"
            keyPassword "infoactiva123"
            storeFile file("android/app/infoactiva_key.jks")
            storePassword "infoactiva123"
        }
    }

    buildTypes {
        release {
            signingConfig = signingConfigs.getByName("release")
            isMinifyEnabled = false
            shrinkResources = false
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
    implementation("org.jetbrains.kotlin:kotlin-stdlib:1.9.10")
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("com.google.android.material:material:1.11.0")
    implementation("androidx.constraintlayout:constraintlayout:2.2.0")
}

flutter {
    source = "../.."
}
