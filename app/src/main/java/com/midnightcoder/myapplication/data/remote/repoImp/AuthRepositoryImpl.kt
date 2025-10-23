package com.midnightcoder.myapplication.data.remote.repoImp

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.PhoneAuthCredential
import com.google.firebase.auth.PhoneAuthOptions
import com.midnightcoder.myapplication.domain.repository.AuthRepository
import android.app.Activity
import android.util.Log
import com.google.firebase.FirebaseException
import com.google.firebase.auth.*
import java.util.concurrent.TimeUnit

class AuthRepositoryImpl(
    private val firebaseAuth: FirebaseAuth,
    private var resendToken: PhoneAuthProvider.ForceResendingToken? = null
) : AuthRepository {
    override fun sendOtp(
        phoneNumber: String,
        activity: Activity,
        onVerificationCompleted: (Boolean, String) -> Unit,
        onVerificationFailed: (Exception) -> Unit
    ) {
        val options = PhoneAuthOptions.newBuilder(firebaseAuth)
            .setPhoneNumber(phoneNumber)
            .setTimeout(60L, TimeUnit.SECONDS)
            .setActivity(activity)
            .setCallbacks(object : PhoneAuthProvider.OnVerificationStateChangedCallbacks() {

                override fun onVerificationCompleted(credential: PhoneAuthCredential) {
                    Log.d("PhoneAuth", "Auto verification success")
                    signInWithPhoneAuthCredential(credential)
                    onVerificationCompleted(true, "otp sent")
                }

                override fun onVerificationFailed(e: FirebaseException) {
                    Log.e("PhoneAuth", "Verification failed: ${e.message}")
                    onVerificationFailed(e)

                }

                override fun onCodeSent(
                    verificationId: String,
                    token: PhoneAuthProvider.ForceResendingToken
                ) {
                    Log.d("PhoneAuth", "Code sent to $phoneNumber")
                    resendToken = token

                }
            })
            .build()

        PhoneAuthProvider.verifyPhoneNumber(options)
    }



    override fun verifyOtp(
        otp: String,
        verificationId:String?,
        onVerificationCompleted: (Boolean,String) -> Unit,
        onVerificationFailed: (Exception) -> Unit
    ) {
        val verificationId =verificationId ?: return
        val credential = PhoneAuthProvider.getCredential(verificationId, otp)
        signInWithPhoneAuthCredential(credential)
    }

    override fun signInWithPhoneAuthCredential(
        credential: PhoneAuthCredential
    ) {
        firebaseAuth.signInWithCredential(credential)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    val user = task.result?.user
                    Log.d("PhoneAuth", "Sign-in success: ${user?.phoneNumber}")

                } else {
                    Log.e("PhoneAuth", "Sign-in failed", task.exception)

                }
            }
    }
}