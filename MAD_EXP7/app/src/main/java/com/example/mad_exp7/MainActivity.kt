package com.example.mad_exp7

import android.Manifest
import android.content.ContentValues
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.BitmapFactory
import android.location.Location
import android.location.LocationManager
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat

class MainActivity : AppCompatActivity() {

    private lateinit var locationText: TextView
    private lateinit var imageView: ImageView
    private lateinit var locationManager: LocationManager

    private val LOCATION_CODE = 1
    private val IMAGE_CODE = 2

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        locationText = findViewById(R.id.locationText)
        imageView = findViewById(R.id.imageView)

        val btnLocation = findViewById<Button>(R.id.btnLocation)
        val btnImage = findViewById<Button>(R.id.btnImage)

        locationManager = getSystemService(LOCATION_SERVICE) as LocationManager

        // 📍 Get Location
        btnLocation.setOnClickListener {
            getLocation()
        }

        // 🖼 Open Gallery
        btnImage.setOnClickListener {
            openGallery()
        }

        // 🔥 Save drawable image to gallery (IMPORTANT)
        saveImageToGallery()
    }

    private fun getLocation() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
            != PackageManager.PERMISSION_GRANTED &&
            ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION)
            != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(
                this,
                arrayOf(
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                ),
                LOCATION_CODE
            )
            return
        }

        val location: Location? =
            locationManager.getLastKnownLocation(LocationManager.GPS_PROVIDER)

        if (location != null) {
            locationText.text = "Lat: ${location.latitude}\nLng: ${location.longitude}"
        } else {
            locationText.text = "Set location in emulator"
        }
    }

    // 📂 Open Gallery
    private fun openGallery() {
        val intent = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
        startActivityForResult(intent, IMAGE_CODE)
    }

    // 📥 Get selected image
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == IMAGE_CODE && resultCode == RESULT_OK) {
            val uri: Uri? = data?.data
            imageView.setImageURI(uri)
        }
    }

    // 🔥 Save drawable image into gallery
    private fun saveImageToGallery() {
        val bitmap = BitmapFactory.decodeResource(resources, R.drawable.img)

        val values = ContentValues().apply {
            put(MediaStore.Images.Media.DISPLAY_NAME, "my_image.jpg")
            put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg")
        }

        val uri = contentResolver.insert(
            MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
            values
        )

        uri?.let {
            contentResolver.openOutputStream(it)?.use { stream ->
                bitmap.compress(android.graphics.Bitmap.CompressFormat.JPEG, 100, stream)
            }
            Toast.makeText(this, "Image added to Gallery", Toast.LENGTH_SHORT).show()
        }
    }
}