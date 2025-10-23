package com.midnightcoder.myapplication.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class SendOtpRequest(val phoneNumber: String)

@Serializable
data class VerifyOtpRequest(val phoneNumber: String, val otp: String)