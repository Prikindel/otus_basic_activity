package com.example.myapplication

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.content.pm.ResolveInfo
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.net.toUri

class MainActivity : AppCompatActivity() {

    private var button: Button? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        button = findViewById(R.id.button)

//        println(getGeoIntentPackageNames(this))

        button?.setOnClickListener {
            try {
                val intent = openSecondIntent()
                startActivity(intent)
            } catch (e: Exception) {
                Log.e("TAG", e.message.toString())
                Toast.makeText(this, e.message, Toast.LENGTH_SHORT).show()
            }
        }
    }

//    fun getGeoIntentPackageNames(context: Context): List<String> {
//        return getAllInstalledPackages(context).onEach { println(it) }
//    }
//
//    fun getAllInstalledPackages(context: Context): List<String> {
//        val packageManager = context.packageManager
//        val packages = packageManager.getInstalledPackages(PackageManager.MATCH_ALL)
//        return packages.map { it.packageName }
//    }


    fun openSecondIntent(): Intent {
//        val intent = Intent(this, SecondActivity::class.java)
//        startActivity(intent)
//        return Intent("SecondActivityIntent")
//        return Intent(this, SecondActivity::class.java)
//            .putExtra(KEY1, 1)
//            .putExtra(KEY2, "Otus")
        return SecondActivity.newIntent(
            context = this,
            number = 1,
            name = "Otus",
            people = People(
                name = "Maxim",
                age = 3,
                address = Address("Moscow", "Russia")
            )
        )
    }

    fun openBrowser(): Intent {
        return Intent(Intent.ACTION_VIEW, "https://otus.ru".toUri())
    }

    fun openTel(): Intent {
        return Intent(Intent.ACTION_DIAL, "tel:89998003535".toUri())
    }

    fun openMail(): Intent {
        return Intent(Intent.ACTION_VIEW, "qr:".toUri())
//        return Intent(Intent.ACTION_SENDTO, "mailto:android@otus.ru".toUri())
    }

    fun openMap(): Intent {
        return Intent(Intent.ACTION_VIEW, "geo:55.754287,37.710320?q=bar".toUri())
            .setPackage("com.google.android.apps.maps")
    }
}