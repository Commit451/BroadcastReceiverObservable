plugins {
    id("com.android.application")
}

android {
    namespace = "com.commit451.broadcastreceiverobservable.sample"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.commit451.broadcastreceiverobservable.sample"
        // appcompat 1.8 requires API 23; the library still supports API 21.
        minSdk = 23
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    implementation("androidx.appcompat:appcompat:1.8.0")
    implementation("io.reactivex.rxjava3:rxandroid:3.0.2")
    implementation(project(":broadcastreceiverobservable"))
}
