package com.example.myapplication

import android.Manifest
import android.content.Context
import android.content.Intent
import androidx.activity.result.launch
import android.content.pm.PackageManager
import android.net.Uri
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.provider.Settings
import android.util.Log
import android.view.View
import android.view.View.OnClickListener
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat


class MainActivityPermission : AppCompatActivity() {

    private var button: Button? = null

    private val cameraPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        when {
            granted -> openCamera()
            !shouldShowRequestPermissionRationale(Manifest.permission.CAMERA) -> {
                Toast.makeText(this, "Нам нужно за тобой подглядывать. ДАЙ КАМЕРУ", Toast.LENGTH_SHORT).show()
                val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
                    data = Uri.fromParts("package", packageName, null)
                }
                startActivity(intent)
            }
            else -> Toast.makeText(this, "Потом побробуешь еще", Toast.LENGTH_SHORT).show()
        }
    }

    private val multiplePermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { result ->
        val isCameraGranted = result[Manifest.permission.CAMERA]
        val isLocationGranted = result[Manifest.permission.ACCESS_COARSE_LOCATION]

        Toast.makeText(this, "Camera granted: $isCameraGranted, Location granted: $isLocationGranted", Toast.LENGTH_SHORT).show()
    }

    private val pictureLauncher = registerForActivityResult(
        ActivityResultContracts.TakePicturePreview()
    ) {
        findViewById<ImageView>(R.id.image_view).setImageBitmap(it)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        button = findViewById(R.id.button)
        button?.setOnClickListener {
//            if (ContextCompat.checkSelfPermission(
//                    this,
//                    Manifest.permission.CAMERA
//                ) == PackageManager.PERMISSION_GRANTED
//            ) {
//                openCamera()
//            } else {
//                cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
//            }

            multiplePermissionLauncher.launch(
                arrayOf(
                    Manifest.permission.CAMERA,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                )
            )
        }
    }

    private fun openCamera() {
        pictureLauncher.launch()
    }

}