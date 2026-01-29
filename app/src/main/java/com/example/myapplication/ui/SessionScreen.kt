package com.example.myapplication.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.viewmodel.AuthState
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Locale

@Composable
fun SessionScreen(state: AuthState, onLogout: () -> Unit) {
    var duration by remember { mutableStateOf("00:00") }

    LaunchedEffect(state.sessionStartTime) {
        while (state.sessionStartTime != null) {
            val now = System.currentTimeMillis()
            val diff = now - (state.sessionStartTime.time)
            val minutes = (diff / (1000 * 60)) % 60
            val seconds = (diff / 1000) % 60
            duration = String.format("%02d:%02d", minutes, seconds)
            delay(1000)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Session Started: ${state.sessionStartTime?.let { SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(it) } ?: ""}")
        Spacer(modifier = Modifier.height(16.dp))
        Text("Duration: $duration")
        Spacer(modifier = Modifier.height(32.dp))
        Button(onClick = onLogout) {
            Text("Logout")
        }
    }
}
