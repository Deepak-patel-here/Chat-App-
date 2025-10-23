package com.midnightcoder.myapplication.domain.repository

import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.request.*
import io.ktor.http.*
import kotlinx.serialization.Serializable
import javax.inject.Inject


interface OtpRepository {

    suspend fun sendOtp(phoneNumber: String): Boolean
    suspend fun verifyOtp(phoneNumber: String, otp: String): Boolean
}