package com.example.taskappbackgroundnotifier.receiver


import android.app.Service
import android.content.Intent
import android.content.pm.ServiceInfo
import android.os.Build
import android.os.IBinder
import android.os.PowerManager
import androidx.core.app.ServiceCompat
import com.example.taskappbackgroundnotifier.data.NotifierPrefs
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

class NotifierService : Service() {

    private val scope = CoroutineScope(Dispatchers.Main)
    private var job: Job? = null
    private var wakeLock: PowerManager.WakeLock? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val helper = NotificationHelper(this)
        val type = if (Build.VERSION.SDK_INT >= 34)
            ServiceInfo.FOREGROUND_SERVICE_TYPE_SPECIAL_USE else 0
        ServiceCompat.startForeground(this, 1, helper.running(), type)

        if (job == null) {
            wakeLock = getSystemService(PowerManager::class.java)
                .newWakeLock(PowerManager.PARTIAL_WAKE_LOCK, "notifier:lock")
                .apply { acquire(10 * 60 * 1000L) } // 10 minutes timeout

            val prefs = NotifierPrefs(this)
            job = scope.launch {
                delay(5000L)              // pehli 5 sec baad
                while (isActive) {
                    prefs.count += 1      // count badhao
                    helper.showHello(prefs.count)
                    delay(30000L)         // phir har 30 sec
                }
            }
        }
        return START_STICKY
    }

    override fun onDestroy() {
        scope.cancel()
        wakeLock?.release()
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null
}