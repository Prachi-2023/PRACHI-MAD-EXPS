package com.example.exp3

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        val btnContinue = findViewById<Button>(R.id.btnContinue)

        btnContinue.setOnClickListener {

            val input = EditText(this)

            AlertDialog.Builder(this)
                .setTitle("Enter UserName")
                .setView(input)
                .setPositiveButton("Submit"){ _,_ ->

                    val name = input.text.toString()

                    val intent = Intent(this, ThirdActivity::class.java)
                    intent.putExtra("userName",name)

                    startActivity(intent)
                }
                .setNegativeButton("Cancel",null)
                .show()
        }
    }
}