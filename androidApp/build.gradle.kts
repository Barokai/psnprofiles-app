import org.jetbrains.kotlin.gradle.dsl.JvmTarget

// Kotlin support is built into the Android Gradle Plugin (9.0+).
plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.compose.compiler)
}

val appVersionName = (findProperty("app.versionName") as? String) ?: "1.0.0"

base {
    // Results in PSNP-v<version>-debug.apk
    archivesName.set("PSNP-v$appVersionName")
}

android {
    compileSdk = (findProperty("android.compileSdk") as String).toInt()
    namespace = "com.psnp.app"

    sourceSets["main"].manifest.srcFile("src/androidMain/AndroidManifest.xml")
    sourceSets["main"].kotlin.directories.add("src/androidMain/kotlin")
    sourceSets["main"].res.directories.add("src/androidMain/res")

    defaultConfig {
        applicationId = "com.psnp.app"
        minSdk = (findProperty("android.minSdk") as String).toInt()
        targetSdk = (findProperty("android.targetSdk") as String).toInt()
        versionCode = (findProperty("app.versionCode") as? String)?.toInt() ?: 1
        versionName = appVersionName
    }
    signingConfigs {
        getByName("debug") {
            storeFile = file(project.findProperty("signing.storeFile") ?: "debug.keystore")
            storePassword = project.findProperty("signing.storePassword") as? String ?: "android"
            keyAlias = project.findProperty("signing.keyAlias") as? String ?: "androiddebugkey"
            keyPassword = project.findProperty("signing.keyPassword") as? String ?: "android"
        }
    }

    buildTypes {
        getByName("debug") {
            signingConfig = signingConfigs.getByName("debug")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

kotlin {
    jvmToolchain(17)
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_17)
    }
}

dependencies {
    implementation(project(":shared"))
}
