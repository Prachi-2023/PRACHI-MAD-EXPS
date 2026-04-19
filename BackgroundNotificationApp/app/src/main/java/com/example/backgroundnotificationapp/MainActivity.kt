package com.example.backgroundnotificationapp

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Color
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {

    private lateinit var statusTv: TextView

    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted: Boolean ->
        if (isGranted) {
            startMyService()
        } else {
            Toast.makeText(this, "Permission denied. Cannot start service.", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        createNotificationChannel()

        val startBtn = findViewById<Button>(R.id.startBtn)
        val stopBtn = findViewById<Button>(R.id.stopBtn)
        statusTv = findViewById(R.id.statusTv)

        startBtn.setOnClickListener {
            Log.d("MainActivity", "Start Button Clicked")
            checkPermissionAndStartService()
        }

        stopBtn.setOnClickListener {
            Log.d("MainActivity", "Stop Button Clicked")
            stopMyService()
        }
    }

    private fun checkPermissionAndStartService() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.POST_NOTIFICATIONS
                ) == PackageManager.PERMISSION_GRANTED
            ) {
                startMyService()
            } else {
                requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            }
        } else {
            startMyService()
        }
    }

    private fun startMyService() {
        Log.d("MainActivity", "Starting Service")
        val intent = Intent(this, MyService::class.java)
        try {
            startForegroundService(intent)
            statusTv.text = "Status: Running"
            statusTv.setTextColor(Color.parseColor("#2E7D32")) // Green
            Toast.makeText(this, "Service Started", Toast.LENGTH_SHORT).show()
        } catch (e: Exception) {
            Log.e("MainActivity", "Error starting service", e)
            statusTv.text = "Status: Error"
            Toast.makeText(this, "Error: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }

    private fun stopMyService() {
        Log.d("MainActivity", "Stopping Service")
        val intent = Intent(this, MyService::class.java)
        stopService(intent)
        statusTv.text = "Status: Stopped"
        statusTv.setTextColor(Color.parseColor("#B71C1C")) // Red
        Toast.makeText(this, "Service Stopped", Toast.LENGTH_SHORT).show()
    }

    private fun createNotificationChannel() {
        val channel = NotificationChannel(
            "channel_id",
            "Background Service Channel",
            NotificationManager.IMPORTANCE_DEFAULT
        ).apply {
            description = "Channel for background service notifications"
        }

        val manager = getSystemService(NotificationManager::class.java)
        manager?.createNotificationChannel(channel)
    }
}
