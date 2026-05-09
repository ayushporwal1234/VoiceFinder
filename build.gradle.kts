plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.ksp) apply false

    //  Hilt plugin
    id("com.google.dagger.hilt.android") version "2.59.2" apply false

    // Firebase SDK

    id("com.google.gms.google-services") version "4.4.4" apply false
}