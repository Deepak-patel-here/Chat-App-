package com.midnightcoder.myapplication.presentation.viewmodels

import android.app.Activity
import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.midnightcoder.myapplication.domain.repository.AuthRepository
import com.midnightcoder.myapplication.domain.repository.OtpRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject



@HiltViewModel
class AuthViewModel @Inject constructor(
    private val otpRepository: OtpRepository
) : ViewModel() {

    val state = mutableStateOf(AuthUiState())


    fun sendOtp(onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            val success = otpRepository.sendOtp(state.value.phoneNumber)
            onResult(success)
        }
    }

    fun verifyOtp(onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            val success = otpRepository.verifyOtp(
                phoneNumber = state.value.phoneNumber,
                otp = state.value.otp
            )
            onResult(success)
        }
    }

    fun updatePhoneNumber(number: String) {
        state.value = state.value.copy(phoneNumber = number)
    }
}


data class AuthUiState(
    val phoneNumber: String = "",
    val otp: String = "",
    val verificationId: String? = null,
    val isLoading: Boolean = false,
    val isOtpSent: Boolean = false,
    val isVerified: Boolean = false,
    val errorMessage: String? = null
)






