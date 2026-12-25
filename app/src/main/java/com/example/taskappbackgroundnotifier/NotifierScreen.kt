package com.example.taskappbackgroundnotifier


import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun NotifierScreen(isRunning: Boolean, denied: Boolean, onClick: () -> Unit) {
    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier.padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Background Notifier", style = MaterialTheme.typography.headlineMedium)
            Spacer(Modifier.height(16.dp))
            Text(
                text = when {
                    denied -> "Permission denied. Allow notifications in Settings."
                    isRunning -> "Running. You can close the app now."
                    else -> "Notifications are off."
                },
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(16.dp))
            Button(onClick = onClick) { Text(if (isRunning) "Stop" else "Start") }
        }
    }
}