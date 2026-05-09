package com.example.finddevice.data.repo

import android.util.Log
import com.example.finddevice.domain.repository.AuthRepository
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.tasks.await

/**
 * Ye class humara authentication ka main logic handle karti hai. Isme hum Firebase Auth ka 
 * use kar rahe hain taaki user login aur signup kar sake. Basically, ye data layer ka part hai 
 * jo interface (AuthRepository) ko implement karta hai.
 */
class AuthRepoImpl(
    private  val firebaseAuth: FirebaseAuth
): AuthRepository{

    /**
     * login function user ke email aur password ko Firebase ke paas bhejta hai. 
     * 'await()' ka use karke hum intezar karte hain jab tak Firebase response nahi de deta. 
     * Agar credentials sahi hote hain toh 'Result.success' milta hai, nahi toh 'catch' block 
     * me error handle ho jati hai.
     */
    override suspend fun login(
        email: String,
        password: String): Result<String> {

        return try
        {
            // Firebase me sign in request bhej rahe hain
            firebaseAuth.signInWithEmailAndPassword(email,password)
                .await()
            Log.d("Login","Login successfully")
            Result.success("Login Success")

        }
        catch (e : Exception){
            // Agar credentials galat hain ya internet nahi hai toh yahan error aayega
            Log.d("Login","Login fail",e)
            Result.failure(e)
        }
    }

    /**
     * signup function naya account banane ke liye hai. Ye email aur password Firebase me 
     * register karta hai. Agar email pehle se exist karti hai ya password weak hai toh 
     * ye failure return karega, warna successful creation ka message dega.
     */
    override suspend fun signup(
        email: String,
        password: String
    ): Result<String> {
        return try {
            // Firebase me naya user create kar rahe hain
            firebaseAuth.createUserWithEmailAndPassword(email,password)
                .await()
            Log.d("Signup","Signup successfully")
            Result.success("Signup Success")
        }catch (e : Exception){
            // Error hone par failure object bhej rahe hain
            Log.e("Signup", "Signup fail", e)
            Result.failure(e)
        }
    }
}