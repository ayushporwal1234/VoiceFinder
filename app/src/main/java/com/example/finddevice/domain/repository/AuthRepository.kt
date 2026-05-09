package com.example.finddevice.domain.repository

interface AuthRepository{

    suspend fun  login(
        email: String,
        password: String
    ): Result <String>

    //
    suspend fun signup(
        email: String,
        password: String
    ): Result<String>
}