package com.example.myapplication.viewmodel

import java.util.Date

data class AuthState(
    val email: String = "",
    val otp: String = "",
    val isOtpSent: Boolean = false,
    val otpError: String? = null,
    val attempts: Int = 0,
    val isLoggedIn: Boolean = false,
    val sessionStartTime: Date? = null
)
