plugins {
    id("com.android.application")
}

android {
    namespace = "com.chronosflap.watchface"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.chronosflap.watchface"
        minSdk = 34
        targetSdk = 34
        versionCode = 1
        versionName = "1.0.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }
}

dependencies {
    // Watch Face Format (WFF) requires zero executable code dependencies.
}