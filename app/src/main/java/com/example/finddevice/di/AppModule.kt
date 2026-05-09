package com.example.finddevice.di

import com.example.finddevice.data.repo.AuthRepoImpl
import com.example.finddevice.domain.repository.AuthRepository
import com.google.firebase.auth.FirebaseAuth
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Ye 'AppModule' humare Dependency Injection (Dagger Hilt) ka setup hai. 
 * Iska kaam hai poore app me objects (jaise FirebaseAuth aur Repository) provide karna 
 * taaki humein baar-baar manually objects na banane padein.
 */
@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    /**
     * Ye function Firebase Authentication ka instance provide karta hai. 
     * '@Singleton' ka matlab hai ki poore app me iska ek hi object rahega.
     */
    @Provides
    @Singleton
    fun provideFirebaseAuth(): FirebaseAuth{
        return FirebaseAuth.getInstance()
    }

    /**
     * Ye function AuthRepository ka object banata hai. Hum yahan batate hain ki 
     * jab bhi app ko AuthRepository chahiye ho, toh use 'AuthRepoImpl' ka object de do.
     */
    @Provides
    @Singleton
    fun provideAuthRepository(
        firebaseAuth: FirebaseAuth
    ): AuthRepository{
        return AuthRepoImpl(firebaseAuth)
    }
}