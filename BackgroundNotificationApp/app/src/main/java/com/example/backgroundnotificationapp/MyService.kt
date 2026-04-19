package com.example.backgroundnotificationapp

import android.app.Service
import android.content.Intent
import android.content.pm.ServiceInfo
import android.os.Build
import android.os.IBinder
import android.util.Log
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat

class MyService : Service() {

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        Log.d("MyService", "Service started")

        val notification = NotificationCompat.Builder(this, "channel_id")
            .setContentTitle("Service Active")
            .setContentText("Background task is running...")
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setOngoing(true)
            .build()

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            startForeground(1, notification, ServiceInfo.FOREGROUND_SERVICE_TYPE_SPECIAL_USE)
        } else {
            startForeground(1, notification)
        }

        Thread {
            while (true) {
                try {
                    Thread.sleep(10000)
                } catch (_: InterruptedException) {
                    break
                }

                Log.d("MyService", "Executing periodic task")
                val builder = NotificationCompat.Builder(this, "channel_id")
                    .setContentTitle("Service Update")
                    .setContentText("Task executed at ${System.currentTimeMillis()}")
                    .setSmallIcon(android.R.drawable.ic_dialog_info)
                    .setPriority(NotificationCompat.PRIORITY_HIGH)

                try {
                    NotificationManagerCompat.from(this)
                        .notify(System.currentTimeMillis().toInt(), builder.build())
                } catch (e: SecurityException) {
                    Log.e("MyService", "SecurityException: Notification permission not granted", e)
                }
            }
        }.start()

        return START_STICKY
    }

    override fun onBind(intent: Intent?): IBinder? = null
}
