package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.result.launch
import androidx.appcompat.app.AppCompatActivity

class MainActivityNew : AppCompatActivity() {

    private var button: Button? = null

    private val secondActivityLauncher = registerForActivityResult(
        ContractSecondActivity()
    ) {
        Toast.makeText(this, it, Toast.LENGTH_SHORT).show()
    }

    /*private val secondActivityLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { data ->
        println("MainActivityNew")
        when (data.resultCode) {
            RESULT_OK -> {
                val result = data.data?.getStringExtra(SecondActivity.RESULT_KEY)
                Toast.makeText(this, result, Toast.LENGTH_SHORT).show()
            }
            RESULT_CANCELED -> {
                Toast.makeText(this, "Canceled", Toast.LENGTH_SHORT).show()
            }
            else -> {
                Toast.makeText(this, "Error", Toast.LENGTH_SHORT).show()
            }
        }
    }*/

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
//            openSecondIntent()
            pictureLauncher.launch()
        }
    }

    fun openSecondIntent() {
//        val intent = Intent(this, SecondActivity::class.java).apply {
//            putExtra(KEY1, "Hello")
//            putExtra(KEY2, 123)
//            putExtra(KEY3, People("Maksim", 18))
//        }
        val data = People("Maksim", 18)
        secondActivityLauncher.launch(data)
    }

}