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

    val signingPath = System.getenv("NJJ_KEYSTORE_PATH")
    val signingPassword = System.getenv("NJJ_STORE_PASSWORD")
    val signingKeyPassword = System.getenv("NJJ_KEY_PASSWORD")
    if (signingPath != null && signingPassword != null && signingKeyPassword != null) {
        signingConfigs {
            create("club") {
                storeFile = file(signingPath)
                storePassword = signingPassword
                keyAlias = "njj"
                keyPassword = signingKeyPassword
            }
        }
        buildTypes {
            release {
                isMinifyEnabled = false
                signingConfig = signingConfigs.getByName("club")
            }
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
