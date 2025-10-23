package com.midnightcoder.myapplication.di

import com.google.firebase.auth.FirebaseAuth
import com.midnightcoder.myapplication.data.remote.repoImp.AuthRepositoryImpl
import com.midnightcoder.myapplication.domain.repository.AuthRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent


@Module
@InstallIn(SingletonComponent::class)
object FirebaseModule {

    @Provides
    fun provideFirebaseAuth(): FirebaseAuth = FirebaseAuth.getInstance()

    @Provides
    fun provideAuthRepository(firebaseAuth: FirebaseAuth): AuthRepository= AuthRepositoryImpl(firebaseAuth = firebaseAuth)
}