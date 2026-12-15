plugins {
    id("com.android.application")
}

android {
    namespace = "fr.nicejiujitsu.sparring"
    compileSdk = 34

    defaultConfig {
        applicationId = "fr.nicejiujitsu.sparring"
        minSdk = 24
        targetSdk = 34
        versionCode = (System.getenv("GITHUB_RUN_NUMBER") ?: "1").toInt()
        versionName = "1." + (System.getenv("GITHUB_RUN_NUMBER") ?: "0")
    }

    // Même clé à chaque version : les mises à jour s'installent par-dessus l'ancienne application
    signingConfigs {
        create("club") {
            storeFile = file("njj-release.jks")
            storePassword = "njjsparring"
            keyAlias = "njj"
            keyPassword = "njjsparring"
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            signingConfig = signingConfigs.getByName("club")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    implementation("androidx.webkit:webkit:1.11.0")
}
