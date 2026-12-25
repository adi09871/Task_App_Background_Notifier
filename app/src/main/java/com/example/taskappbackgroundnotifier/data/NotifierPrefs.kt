package com.example.taskappbackgroundnotifier.data



import android.content.Context
import androidx.core.content.edit

class NotifierPrefs(context: Context) {

    private val prefs = context.getSharedPreferences("notifier", Context.MODE_PRIVATE)

    var isRunning: Boolean
        get() = prefs.getBoolean("is_running", false)
        set(value) { prefs.edit { putBoolean("is_running", value) } }

    var count: Int
        get() = prefs.getInt("count", 0)
        set(value) { prefs.edit { putInt("count", value) } }
}