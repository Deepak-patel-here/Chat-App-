package com.midnightcoder.myapplication.data.remote.repoImp

import com.midnightcoder.myapplication.domain.repository.OtpRepository
import io.ktor.client.HttpClient
import io.ktor.client.call.*
import io.ktor.client.request.*
import io.ktor.http.ContentType
import io.ktor.http.contentType
import kotlinx.serialization.Serializable
import javax.inject.Inject

@Serializable
data class SendOtpRequest(val phoneNumber: String)

@Serializable
data class VerifyOtpRequest(val phoneNumber: String, val otp: String)

class OtpRepositoryImpl @Inject constructor(
    private val client: HttpClient,
    private val baseUrl: String
) : OtpRepository {

    override suspend fun sendOtp(phoneNumber: String): Boolean {
        return try {
            val response: String = client.post("$baseUrl/send") {
                contentType(ContentType.Application.Json)
                setBody(SendOtpRequest(phoneNumber))
            }.body()
            println("Send OTP Response: $response")
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }

    override suspend fun verifyOtp(phoneNumber: String, otp: String): Boolean {
        return try {
            val response: String = client.post("$baseUrl/verify") {
                contentType(ContentType.Application.Json)
                setBody(VerifyOtpRequest(phoneNumber, otp))
            }.body()
            println("Verify OTP Response: $response")
            response.contains("success", ignoreCase = true)
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }
}
