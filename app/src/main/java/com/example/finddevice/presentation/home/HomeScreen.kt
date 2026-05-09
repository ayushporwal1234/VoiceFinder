package com.example.finddevice.presentation.home

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.navigation.NavController

@Composable
fun HomeScreen(navController: NavController) {

    Button(
        onClick = {
            navController.navigate("settings")
        }
    ) {
        Text("Go To Settings")
    }
}