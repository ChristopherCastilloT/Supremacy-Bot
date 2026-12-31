​plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
`android {` `    namespace = "com.example.supremacybot"` `    compileSdk = 34`
    defaultConfig {
        applicationId = "com.example.supremacybot"
        minSdk = 21
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }
}
``
dependencies {
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1")
    implementation("cz.adaptech.tesseract4android:tesseract4android:4.7.0")
}
