package com.example.myapplication

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.webkit.WebView
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.IntentCompat

private const val TAG = "TAG"

class SecondActivity : AppCompatActivity() {

    private var button: Button? = null

    private val number: Int by lazy { intent.getIntExtra(KEY1, 0) }
    private val json: String by lazy { intent.getStringExtra(KEY2) ?: "{}" }
    private val people: People? by lazy {
        IntentCompat.getParcelableExtra(intent, KEY3, People::class.java)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)
        Log.i(TAG, "call onCreate second")

//        findViewById<WebView>(R.id.webview).loadUrl(intent.data?.host ?: "https://otus.ru")

//        Log.i(TAG, "Value by \'$KEY1\' is ${intent.getIntExtra(KEY1, 0)}")
//        Log.i(TAG, intent.getStringExtra(KEY2).orEmpty())

        findViewById<TextView>(R.id.text).run {
            text = "$number $json\n$people"
            if (people != null && people!!.age >= 18) {
                this.setTextColor(resources.getColor(android.R.color.holo_green_dark))
            } else {
                this.setTextColor(resources.getColor(android.R.color.holo_red_dark))
            }
        }

        button = findViewById(R.id.button2)
        button?.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onRestart() {
        super.onRestart()
        Log.i(TAG, "call onRestart second")
    }

    override fun onStart() {
        super.onStart()
        Log.i(TAG, "call onStart second")
    }

    override fun onResume() {
        super.onResume()
        Log.i(TAG, "call onResume second")
    }

    override fun onPause() {
        super.onPause()
        Log.i(TAG, "call onPause second")
    }

    override fun onStop() {
        super.onStop()
        Log.i(TAG, "call onStop second")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.i(TAG, "call onDestroy second")
    }

    companion object {
        const val KEY1 = "key1"
        const val KEY2 = "key2"
        const val KEY3 = "key3"

        fun newIntent(
            context: Context,
            number: Int,
            json: String
        ): Intent = Intent(context, SecondActivity::class.java)
            .putExtra(KEY1, number)
            .putExtra(KEY2, json)
    }
}