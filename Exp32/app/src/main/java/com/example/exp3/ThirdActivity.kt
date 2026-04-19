package com.example.exp3

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.net.toUri

class ThirdActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_third)

        // Updated to match the key passed from SecondActivity
        val name = intent.getStringExtra("userName")

        val welcome = findViewById<TextView>(R.id.tvWelcome)
        val btnWebsite = findViewById<Button>(R.id.btnWebsite)

        welcome.text = getString(R.string.welcome_message, name ?: "User")

        if(savedInstanceState == null){
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, FragmentOne())
                .commit()
        }

        btnWebsite.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW)
            intent.data = "https://www.who.int".toUri()
            startActivity(intent)
        }
    }
}
