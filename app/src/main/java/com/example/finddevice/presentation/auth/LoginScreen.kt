package com.example.finddevice.presentation.auth

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.navigation.NavController

@Composable
fun LoginScreen(navController: NavController) {

    Button(
        onClick = {
            navController.navigate("home")
        }
    ) {
        Text("Login")
    }
}