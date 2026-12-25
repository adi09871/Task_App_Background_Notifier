package com.example.taskappbackgroundnotifier.receiver


import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationCompat
import com.example.taskappbackgroundnotifier.MainActivity

class NotificationHelper(private val context: Context) {

    private val manager = context.getSystemService(NotificationManager::class.java)

    init {
        manager.createNotificationChannel(
            NotificationChannel("running", "Running status", NotificationManager.IMPORTANCE_LOW),
        )
        manager.createNotificationChannel(
            NotificationChannel("hello", "Messages", NotificationManager.IMPORTANCE_HIGH),
        )
    }

    private fun build(channel: String, title: String, text: String): Notification {
        val tap = PendingIntent.getActivity(
            context, 0,
            Intent(context, MainActivity::class.java),
            PendingIntent.FLAG_IMMUTABLE,
        )
        return NotificationCompat.Builder(context, channel)
            .setSmallIcon(android.R.drawable.ic_popup_reminder)
            .setContentTitle(title)
            .setContentText(text)
            .setContentIntent(tap)
            .setAutoCancel(true)
            .build()
    }


    fun running() = build("running", "Notifier is running", "Tap to open the app")


    fun showHello(count: Int) {
        // Use a unique notification ID for each message so they don't overwrite each other.
        // We add 1000 to the count to ensure it doesn't conflict with the foreground service ID (1).
        manager.notify(count + 1000, build("hello", "Hello!", "This is background notification #$count"))
    }
}