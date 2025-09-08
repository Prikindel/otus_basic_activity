package com.example.myapplication

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.SecondActivity.Companion.KEY1
import com.example.myapplication.SecondActivity.Companion.KEY2
import com.example.myapplication.SecondActivity.Companion.KEY3

class MainActivity : AppCompatActivity() {

    private var button: Button? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        button = findViewById(R.id.button)

        button?.setOnClickListener {
            val intent = openSecondIntent()
            try {
                startActivity(intent)
            } catch (e: Exception) {
                Toast.makeText(
                    this,
                    "Не удалось обработать Intent",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    fun openSecondIntent(): Intent {
        val people = People("Maxim", 20, Address("Moscow", "Russia"))
//        return SecondActivity.newIntent(this, 10, "{\"value2\":10}")
        return Intent(this, SecondActivity::class.java)
            .putExtra(KEY1, 10)
            .putExtra(KEY2, "{\"value2\":10}")
            .putExtra(KEY3, people)
//        return Intent("SecondActivityIntent")
    }

    fun openBrowser(): Intent {
        return Intent(Intent.ACTION_VIEW, Uri.parse("https://otus.ru"))
    }

    fun openTel(): Intent {
        val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:89998008080"))
        return intent
    }

    fun openMail(): Intent {
        return Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:android@otus.ru"))
    }

    fun openMap(): Intent {
        return Intent(Intent.ACTION_VIEW, Uri.parse("geo:0,0?q=bar"))
            .setPackage("com.google.android.apps.maps")
    }

}