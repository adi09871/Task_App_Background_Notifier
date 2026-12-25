package com.example.taskappbackgroundnotifier.service


import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.example.taskappbackgroundnotifier.data.NotifierPrefs
import com.example.taskappbackgroundnotifier.receiver.NotifierService


class BootReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != Intent.ACTION_BOOT_COMPLETED) return

        if (NotifierPrefs(context).isRunning) {
            context.startForegroundService(Intent(context, NotifierService::class.java))
        }
    }
}