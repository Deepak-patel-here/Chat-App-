package com.midnightcoder.myapplication.domain.repository

import android.app.Activity
import com.google.firebase.auth.PhoneAuthCredential

interface AuthRepository {

    fun sendOtp(
        phoneNumber: String,
        activity: Activity,
        onCodeSent: (String) -> Unit,
        onVerificationCompleted: (Boolean, String) -> Unit,
        onVerificationFailed: (Exception) -> Unit
    )

    fun verifyOtp(
        otp: String,
        verificationId: String?,
        onVerificationCompleted: (Boolean, String) -> Unit,
        onVerificationFailed: (Exception) -> Unit
    )

    fun signInWithPhoneAuthCredential(
        credential: PhoneAuthCredential,
        onVerificationCompleted: (Boolean, String) -> Unit,
        onVerificationFailed: (Exception) -> Unit
    )
}