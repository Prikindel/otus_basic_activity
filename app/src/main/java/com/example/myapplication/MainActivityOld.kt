package com.example.myapplication

import android.content.Intent
import android.net.Uri
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.Toast

const val TAG = "TAG"
const val KEY1 = "key1"
const val KEY2 = "key2"
const val KEY3 = "key3"
const val APP_KEY = 123
const val APP_KEY_2 = 124

class MainActivityOld : AppCompatActivity() {

    private var button: Button? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        button = findViewById(R.id.button)
        button?.setOnClickListener {
            val intent = openSecondIntent()
            startActivityForResult(intent, APP_KEY)
        }
    }

    fun openSecondIntent() = Intent(this, SecondActivity::class.java).apply {
        putExtra(KEY1, "Hello")
        putExtra(KEY2, 123)
        putExtra(KEY3, People("Maksim", 18))
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

//        Log.i("TAG", "requestCode $requestCode, resultCode $resultCode, data $data")

        when (requestCode) {
            APP_KEY -> procesResultSecondActivity(resultCode, data)
            APP_KEY_2 -> procesResultSecondActivityTwo(resultCode, data)
        }
    }

    private fun procesResultSecondActivity(resultCode: Int, data: Intent?) {
        when (resultCode) {
            RESULT_OK -> {
                val result = data?.getStringExtra(SecondActivity.RESULT_KEY)
                Toast.makeText(this, result, Toast.LENGTH_SHORT).show()
            }
            RESULT_CANCELED -> {
                Toast.makeText(this, "Canceled", Toast.LENGTH_SHORT).show()
            }
            else -> {
                Toast.makeText(this, "Error", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun procesResultSecondActivityTwo(resultCode: Int, data: Intent?) {
        when (resultCode) {
            RESULT_OK -> {
                val result = data?.getStringExtra(SecondActivity.RESULT_KEY) ?: "null"
                Toast.makeText(this, result, Toast.LENGTH_SHORT).show()
            }
            RESULT_CANCELED -> {
                Toast.makeText(this, "Canceled", Toast.LENGTH_SHORT).show()
            }
            else -> {
                Toast.makeText(this, "Error", Toast.LENGTH_SHORT).show()
            }
        }
    }

}