package com.example.finddevice

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * Ye humari Application class hai jo app start hote hi sabse pehle run hoti hai.
 * '@HiltAndroidApp' annotation Hilt ko batata hai ki dependency injection yahan se start karna hai.
 */
@HiltAndroidApp
class FindDeviceApp: Application() {
    // App initialization logic yahan likh sakte hain
}