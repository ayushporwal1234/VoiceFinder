package com.example.finddevice.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.finddevice.domain.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * Ye ViewModel humari UI aur Data (Repository) ke beech ka bridge hai. 
 * Iska main kaam hai user authentication ka state manage karna taaki UI ko pata chale 
 * ki login/signup successful hua ya nahi.
 */
class AuthViewModel @Inject constructor(
    private val repository: AuthRepository
): ViewModel(){

    // _authState me hum current status save karte hain (e.g. "Login Success" ya error message)
    private val _authState = MutableStateFlow<String>("")

    // Ye public StateFlow hai jise UI (Compose screens) observe karegi
    val authState: StateFlow<String> = _authState

    /**
     * login function UI se email aur password leta hai aur repository ko call karta hai.
     * Hum viewModelScope.launch use karte hain taaki networking operation background thread 
     * me chale aur app freeze na ho.
     */
    fun login(
        email: String,
        password: String
    ){
        viewModelScope.launch {
            // Repository se login result maang rahe hain
            val result = repository.login(email,password)

            // Agar result sahi hai toh message set karenge, nahi toh error dikhayenge
            _authState.value = result.getOrElse {
                it.message ?: "Error"
            }
        }
    }

    /**
     * signup function naya account banane ke liye repository ko trigger karta hai.
     * Iska logic bhi login jaisa hi hai, bas ye naya user register karne ke liye hai.
     */
    fun signup(
        email: String,
        password: String
    ){
        viewModelScope.launch {
           
            // Naye user ke liye repository ka signup method call ho raha hai
            val result = repository.signup(email,password)
            
            // Result ke basis pe UI state update kar rahe hain
            _authState.value = result.getOrElse { 
                it.message ?: "Error"
            }
        }
    }
}