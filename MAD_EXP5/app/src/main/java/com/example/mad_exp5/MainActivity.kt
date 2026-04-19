package com.example.mad_exp5

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.edit
import com.example.mad_exp5.R

class MainActivity : AppCompatActivity() {

    private lateinit var editName: EditText
    private lateinit var editEmail: EditText
    private lateinit var editAge: EditText
    private lateinit var btnSave: Button
    private lateinit var btnLoad: Button
    private lateinit var btnClear: Button
    private lateinit var textView: TextView

    private lateinit var sharedPreferences: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize Views
        editName = findViewById(R.id.editName)
        editEmail = findViewById(R.id.editEmail)
        editAge = findViewById(R.id.editAge)
        btnSave = findViewById(R.id.btnSave)
        btnLoad = findViewById(R.id.btnLoad)
        btnClear = findViewById(R.id.btnClear)
        textView = findViewById(R.id.textView)

        sharedPreferences = getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)

        // Auto Load Data on start
        loadDataToFields()

        // Save Data
        btnSave.setOnClickListener {
            val name = editName.text.toString().trim()
            val email = editEmail.text.toString().trim()
            val ageString = editAge.text.toString().trim()

            if (name.isEmpty() || email.isEmpty() || ageString.isEmpty()) {
                Toast.makeText(this, getString(R.string.toast_fill_all_fields), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val age = ageString.toIntOrNull() ?: 0

            sharedPreferences.edit {
                putString("name", name)
                putString("email", email)
                putInt("age", age)
            }

            Toast.makeText(this, getString(R.string.toast_data_saved), Toast.LENGTH_SHORT).show()
        }

        // Load Data
        btnLoad.setOnClickListener {
            displayData()
            Toast.makeText(this, getString(R.string.toast_data_loaded), Toast.LENGTH_SHORT).show()
        }

        // Clear Data
        btnClear.setOnClickListener {
            sharedPreferences.edit {
                clear()
            }

            editName.setText("")
            editEmail.setText("")
            editAge.setText("")
            textView.text = getString(R.string.data_cleared_msg)

            Toast.makeText(this, getString(R.string.toast_data_cleared), Toast.LENGTH_SHORT).show()
        }
    }

    private fun loadDataToFields() {
        val name = sharedPreferences.getString("name", "")
        val email = sharedPreferences.getString("email", "")
        val age = sharedPreferences.getInt("age", 0)

        editName.setText(name)
        editEmail.setText(email)
        if (age != 0) {
            editAge.setText(age.toString())
        }
    }

    private fun displayData() {
        val name = sharedPreferences.getString("name", "N/A") ?: "N/A"
        val email = sharedPreferences.getString("email", "N/A") ?: "N/A"
        val age = sharedPreferences.getInt("age", 0)

        textView.text = getString(R.string.display_format, name, email, age)
    }
}
