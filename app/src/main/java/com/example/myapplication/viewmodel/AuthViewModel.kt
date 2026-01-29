package com.example.myapplication.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import timber.log.Timber
import java.util.Date
import kotlin.random.Random

data class OtpData(
    val otp: String,
    val expiry: Long,
    var attempts: Int = 0
)

class AuthViewModel : ViewModel() {

    private val _state = MutableStateFlow(AuthState())
    val state = _state.asStateFlow()

    private val otpStore = mutableMapOf<String, OtpData>()

    fun onEmailChanged(email: String) {
        _state.value = _state.value.copy(email = email)
    }

    fun onOtpChanged(otp: String) {
        _state.value = _state.value.copy(otp = otp, otpError = null)
    }

    fun sendOtp() {
        viewModelScope.launch {
            val email = _state.value.email
            val newOtp = Random.nextInt(100000, 999999).toString()
            val expiryTime = System.currentTimeMillis() + 60_000 // 60 seconds

            otpStore[email] = OtpData(otp = newOtp, expiry = expiryTime)
            Timber.d("OTP generated for $email: $newOtp")

            _state.value = _state.value.copy(
                isOtpSent = true,
                otp = "",
                otpError = null
            )
        }
    }

    fun verifyOtp() {
        viewModelScope.launch {
            val currentState = _state.value
            val email = currentState.email
            val userOtp = currentState.otp
            val otpData = otpStore[email]

            when {
                otpData == null -> {
                    _state.value = currentState.copy(otpError = "No OTP was sent for this email.")
                }
                System.currentTimeMillis() > otpData.expiry -> {
                    Timber.w("OTP validation failure for $email: Expired")
                    _state.value = currentState.copy(otpError = "OTP has expired. Please request a new one.")
                }
                otpData.attempts >= 3 -> {
                    Timber.w("OTP validation failure for $email: Max attempts reached")
                    _state.value = currentState.copy(otpError = "Maximum attempts reached. Please request a new one.")
                }
                userOtp == otpData.otp -> {
                    Timber.d("OTP validation success for $email")
                    _state.value = currentState.copy(isLoggedIn = true, sessionStartTime = Date())
                }
                else -> {
                    otpData.attempts++
                    val remaining = 3 - otpData.attempts
                    Timber.w("OTP validation failure for $email. Attempt: ${otpData.attempts}")
                    _state.value = currentState.copy(otpError = "Invalid OTP. $remaining attempts remaining.")
                }
            }
        }
    }

    fun logout() {
        Timber.d("User ${_state.value.email} logged out.")
        _state.value = AuthState(email = _state.value.email) // Keep email
    }
}
