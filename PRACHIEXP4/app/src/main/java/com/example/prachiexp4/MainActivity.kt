package com.example.prachiexp4

import android.graphics.Color
import android.os.Bundle
import android.view.GestureDetector
import android.view.MotionEvent
import android.widget.*
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SwitchCompat
import androidx.core.graphics.toColorInt

class MainActivity : AppCompatActivity() {

    private lateinit var gestureDetector: GestureDetector

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val textView = findViewById<TextView>(R.id.textView)
        val button = findViewById<Button>(R.id.btnHelp)
        val switch = findViewById<SwitchCompat>(R.id.switchMode)
        val layout = findViewById<LinearLayout>(R.id.mainLayout)

        // ---------------- EVENTS ----------------

        button.setOnClickListener {
            textView.text = getString(R.string.emergency_alert_sent)
            Toast.makeText(this, R.string.emergency_alert_sent, Toast.LENGTH_SHORT).show()
        }

        button.setOnLongClickListener {
            textView.text = getString(R.string.calling_caregiver)
            Toast.makeText(this, R.string.calling_caregiver, Toast.LENGTH_SHORT).show()
            true
        }

        switch.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                layout.setBackgroundColor("#D3D3D3".toColorInt())
            } else {
                layout.setBackgroundColor(Color.WHITE)
            }
        }

        // ---------------- GESTURES ----------------

        gestureDetector = GestureDetector(this,
            object : GestureDetector.SimpleOnGestureListener() {

                override fun onDoubleTap(e: MotionEvent): Boolean {
                    textView.text = getString(R.string.medicine_time_msg)
                    Toast.makeText(this@MainActivity, R.string.medicine_time_toast, Toast.LENGTH_SHORT).show()
                    return true
                }

                override fun onFling(
                    e1: MotionEvent?,
                    e2: MotionEvent,
                    velocityX: Float,
                    velocityY: Float
                ): Boolean {

                    if (e1 != null && e2.x - e1.x > 100) {
                        showContacts()
                    }
                    return true
                }

                override fun onLongPress(e: MotionEvent) {
                    textView.text = getString(R.string.voice_assistant_activated)
                    Toast.makeText(this@MainActivity, R.string.voice_assistant_activated, Toast.LENGTH_SHORT).show()
                }
            })

        layout.setOnTouchListener { v, event ->
            if (event.action == MotionEvent.ACTION_DOWN) {
                v.performClick()
            }
            gestureDetector.onTouchEvent(event)
            true
        }

        // ---------------- BACK BUTTON ----------------

        onBackPressedDispatcher.addCallback(this,
            object : OnBackPressedCallback(true) {
                override fun handleOnBackPressed() {
                    AlertDialog.Builder(this@MainActivity)
                        .setTitle(R.string.exit_app)
                        .setMessage(R.string.exit_confirm)
                        .setPositiveButton(R.string.yes) { _, _ -> finish() }
                        .setNegativeButton(R.string.no) { dialog, _ -> dialog.dismiss() }
                        .show()
                }
            })
    }

    private fun showContacts() {

        val contacts = arrayOf(
            "John Doe - 1234567890",
            "Jane Smith - 9876543210",
            "Alice - 5551234567"
        )

        AlertDialog.Builder(this)
            .setTitle(R.string.caregiver_contacts)
            .setItems(contacts) { _, which ->
                Toast.makeText(this, contacts[which], Toast.LENGTH_SHORT).show()
            }
            .setPositiveButton(R.string.close) { dialog, _ -> dialog.dismiss() }
            .show()
    }
}
