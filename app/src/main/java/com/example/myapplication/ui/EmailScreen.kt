package com.example.myapplication.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.myapplication.viewmodel.AuthState

@Composable
fun EmailScreen(
    state: AuthState,
    onEmailChange: (String) -> Unit,
    onOtpChange: (String) -> Unit,
    onSendOtp: () -> Unit,
    onVerifyOtp: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {

        OutlinedTextField(
            value = state.email,
            onValueChange = onEmailChange,
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth(),
            isError = state.otpError != null
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (state.isOtpSent) {
            OutlinedTextField(
                value = state.otp,
                onValueChange = onOtpChange,
                label = { Text("OTP") },
                modifier = Modifier.fillMaxWidth(),
                isError = state.otpError != null
            )
            state.otpError?.let {
                Text(it, color = Color.Red)
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onVerifyOtp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Verify OTP")
            }

        } else {
            Button(
                onClick = onSendOtp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Send OTP")
            }
        }
    }
}
