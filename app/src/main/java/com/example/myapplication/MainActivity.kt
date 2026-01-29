package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.ui.EmailScreen
import com.example.myapplication.ui.SessionScreen
import com.example.myapplication.ui.theme.MyApplicationTheme
import com.example.myapplication.viewmodel.AuthViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MyApplicationTheme {

                val viewModel: AuthViewModel = viewModel()
                val state by viewModel.state.collectAsState()

                if (state.isLoggedIn) {
                    SessionScreen(state = state, onLogout = viewModel::logout)
                } else {
                    EmailScreen(
                        state = state,
                        onEmailChange = viewModel::onEmailChanged,
                        onOtpChange = viewModel::onOtpChanged,
                        onSendOtp = viewModel::sendOtp,
                        onVerifyOtp = viewModel::verifyOtp
                    )
                }
            }
        }
    }
}
