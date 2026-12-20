package com.example.lab02

import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.util.Log
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SyncService : Service() {

    private val scope = CoroutineScope(Dispatchers.IO + SupervisorJob())

    @Volatile
    private var isRunning = false

    override fun onCreate() {
        super.onCreate()
        Log.d("SyncService", "onCreate - service created")
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        Log.d("SyncService", "onStartCommand - starting background sync")
        isRunning = true

        // Simulated background counter/sync loop on the IO dispatcher
        scope.launch {
            var counter = 1
            while (isRunning) {
                Log.d("SyncService", "Sync progress: $counter")
                counter++
                delay(2000)                       // logs every 2 seconds
            }
            Log.d("SyncService", "Sync loop stopped cleanly")
        }
        return START_NOT_STICKY
    }

    // Started service - nothing to bind
    override fun onBind(intent: Intent?): IBinder? = null

    override fun onDestroy() {
        Log.d("SyncService", "onDestroy - service stopped")
        isRunning = false                        // stops the loop
        scope.cancel()                           // cancels the coroutine
        super.onDestroy()
    }
}
