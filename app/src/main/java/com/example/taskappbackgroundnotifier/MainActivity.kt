package com.example.taskappbackgroundnotifier

import android.Manifest
import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
import androidx.compose.runtime.*
import com.example.taskappbackgroundnotifier.data.NotifierPrefs
import com.example.taskappbackgroundnotifier.receiver.NotifierService

import com.example.taskappbackgroundnotifier.ui.theme.TaskAppBackgroundNotifierTheme

class MainActivity : ComponentActivity() {

    private var isRunning by mutableStateOf(value = false)
    private var denied by mutableStateOf(value = false)

    private val permission =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
            denied = !granted
            if (granted) start()
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TaskAppBackgroundNotifierTheme {
                NotifierScreen(isRunning, denied) {
                    when {
                        isRunning -> stop()
                        denied -> {
                            val intent = Intent(android.provider.Settings.ACTION_APP_NOTIFICATION_SETTINGS).apply {
                                putExtra(android.provider.Settings.EXTRA_APP_PACKAGE, packageName)
                            }
                            startActivity(intent)
                        }
                        Build.VERSION.SDK_INT >= 33 ->
                            permission.launch(Manifest.permission.POST_NOTIFICATIONS)
                        else -> start()
                    }
                }
            }
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onResume() {
        super.onResume()
        isRunning = NotifierPrefs(this).isRunning
        if (isRunning) startForegroundService(Intent(this, NotifierService::class.java))
    }

    private fun start() {
        NotifierPrefs(this).isRunning = true
        isRunning = true
        startForegroundService(Intent(this, NotifierService::class.java))
    }

    private fun stop() {
        NotifierPrefs(this).apply { isRunning = false; count = 0 }
        isRunning = false
        stopService(Intent(this, NotifierService::class.java))
    }
}