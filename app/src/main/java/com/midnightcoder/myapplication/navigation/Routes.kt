package com.midnightcoder.myapplication.navigation

import kotlinx.serialization.Serializable

sealed class Routes() {
    @Serializable
    object SplashScreen : Routes()

    @Serializable
    object PhoneNumber : Routes()

    @Serializable
    data class OtpVerificationScreen(val number: String) : Routes()

    @Serializable
    object HomeScreen : Routes()

    @Serializable
    object OnBoarding: Routes()
}