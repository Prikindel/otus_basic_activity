package com.example.myapplication

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var button: Button? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        button = findViewById(R.id.button)

        button?.setOnClickListener {
            val myIntent = openSecondIntent()
            try {
                startActivity(myIntent)
            } catch (e: Exception) {
                Toast.makeText(this, "Не удалось обработать intent", Toast.LENGTH_SHORT).show()
            }
        }
    }

    fun openSecondIntent(): Intent {
//        return Intent("SecondActivityIntent")
        return Intent(this, SecondActivity::class.java)
            .putExtra(SecondActivity.KEY1, "Bla bla bla")
            .putExtra(SecondActivity.KEY2, 123)
            .putExtra(SecondActivity.KEY3, People("Vasya Pupkin", 19, Address("Moscow", "Russia")))
//        return SecondActivity.newInstance(this, "Maxim", 29)
    }

    fun openBrowser(): Intent {
        return Intent(Intent.ACTION_VIEW, Uri.parse("https://otus.ru"))
    }

    fun openTel(): Intent {
        return Intent(Intent.ACTION_DIAL, Uri.parse("tel:89996665534"))
    }

    fun openMail(): Intent {
        return Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:android@otus.ru"))
            .setPackage("com.example.myapplication")
    }

    fun openMap(): Intent {
        return Intent(
            Intent.ACTION_VIEW,
            Uri.parse("geo:0,0?q=bar")
        ).setPackage("com.google.android.apps.maps")
    }

}