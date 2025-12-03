package com.example.fieldsafety

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class FloraFaunaActivity : AppCompatActivity() {

    private lateinit var capturedImageView: ImageView

    private val takePicture = registerForActivityResult(ActivityResultContracts.TakePicturePreview()) { bitmap: Bitmap? ->
        bitmap?.let {
            capturedImageView.setImageBitmap(it)
        }
    }

    private val requestPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted: Boolean ->
            if (isGranted) {
                takePicture.launch(null)
            } else {
                Toast.makeText(this, "Camera permission is required to use this feature.", Toast.LENGTH_SHORT).show()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_flora_fauna)

        capturedImageView = findViewById(R.id.captured_image_view)

        val identifyByTextButton = findViewById<Button>(R.id.identify_by_text_button)
        identifyByTextButton.setOnClickListener {
            val intent = Intent(this, TextIdentificationActivity::class.java)
            startActivity(intent)
        }

        val identifyByCameraButton = findViewById<Button>(R.id.identify_by_camera_button)
        identifyByCameraButton.setOnClickListener {
            when {
                ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.CAMERA
                ) == PackageManager.PERMISSION_GRANTED -> {
                    takePicture.launch(null)
                }
                else -> {
                    requestPermissionLauncher.launch(Manifest.permission.CAMERA)
                }
            }
        }
    }
}