package com.midnightcoder.myapplication.data.remote.repoImp

import android.app.Activity
import android.util.Log
import com.google.firebase.FirebaseException
import com.google.firebase.auth.*
import com.midnightcoder.myapplication.domain.repository.AuthRepository
import java.util.concurrent.TimeUnit
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val firebaseAuth: FirebaseAuth,
    private var resendToken: PhoneAuthProvider.ForceResendingToken? = null
) : AuthRepository {

    override fun sendOtp(
        phoneNumber: String,
        activity: Activity,
        onCodeSent: (String) -> Unit,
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
                    signInWithPhoneAuthCredential(credential, onVerificationCompleted = onVerificationCompleted, onVerificationFailed = onVerificationFailed)
                    onVerificationCompleted(true, "Auto verified")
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
                    onCodeSent(verificationId)
                }
            })
            .build()



        PhoneAuthProvider.verifyPhoneNumber(options)
    }

    override fun verifyOtp(
        otp: String,
        verificationId: String?,
        onVerificationCompleted: (Boolean, String) -> Unit,
        onVerificationFailed: (Exception) -> Unit
    ) {
        val id = verificationId ?: return
        val credential = PhoneAuthProvider.getCredential(id, otp)
        signInWithPhoneAuthCredential(credential, onVerificationCompleted, onVerificationFailed)
    }

    override fun signInWithPhoneAuthCredential(
        credential: PhoneAuthCredential,
        onVerificationCompleted: (Boolean, String) -> Unit,
        onVerificationFailed: (Exception) -> Unit
    ) {
        firebaseAuth.signInWithCredential(credential)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    val user = task.result?.user
                    Log.d("PhoneAuth", "Sign-in success: ${user?.phoneNumber}")
                    onVerificationCompleted(true, "Sign-in success")
                } else {
                    Log.e("PhoneAuth", "Sign-in failed", task.exception)
                    onVerificationFailed(task.exception ?: Exception("Sign-in failed"))
                }
            }
    }
}
