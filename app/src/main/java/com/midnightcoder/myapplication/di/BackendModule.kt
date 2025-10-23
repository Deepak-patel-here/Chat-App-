package com.midnightcoder.myapplication.di

import com.midnightcoder.myapplication.data.remote.repoImp.OtpRepositoryImpl
import com.midnightcoder.myapplication.domain.repository.OtpRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import jakarta.inject.Singleton
import kotlinx.serialization.json.Json


@Module
@InstallIn(SingletonComponent::class)
object BackendModule {

    @Provides
    @Singleton
    fun provideKtorClient(): HttpClient {
        return HttpClient() {
            install(ContentNegotiation) {
                json(Json {
                    prettyPrint = true
                    isLenient = true
                    ignoreUnknownKeys = true
                })
            }
        }
    }

    @Provides
    @Singleton
    fun provideBaseUrl() = "http://10.0.2.2:8080/api/otp"


    @Provides
    fun provideOtpRepository(client: HttpClient, baseUrl: String): OtpRepository {
        return OtpRepositoryImpl(client, baseUrl)
    }
}