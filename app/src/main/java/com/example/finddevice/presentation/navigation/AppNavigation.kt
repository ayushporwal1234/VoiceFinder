package com.example.finddevice.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost         // <--- Zaroori Import
import androidx.navigation.compose.composable      // <--- Zaroori Import
import androidx.navigation.compose.rememberNavController // <--- Zaroori Import
import com.example.finddevice.presentation.auth.LoginScreen
import com.example.finddevice.presentation.auth.SignupScreen
import com.example.finddevice.presentation.home.HomeScreen
import com.example.finddevice.presentation.settings.SettingsScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {
        composable("login") {
            LoginScreen(navController)
        }
        composable("signup") {
            SignupScreen(navController)
        }
        composable("home") {
            HomeScreen(navController)
        }
        composable("settings") {
            SettingsScreen(navController)
        }
    }
}