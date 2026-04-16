package com.example.myapplication

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.IntentCompat
import androidx.core.os.bundleOf

private const val TAG = "TAG"

class SecondActivity : AppCompatActivity() {

    private var button: Button? = null

    private val value1 by lazy { intent?.getIntExtra(KEY1, 0) }
    private val value2 by lazy { intent?.getStringExtra(KEY2) ?: "default" }
    private val people by lazy {
        IntentCompat.getParcelableExtra(intent!!, KEY3, People::class.java)
    }

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)
        Log.i(TAG, "call onCreate second")

        findViewById<TextView>(R.id.text).text = "Value = $value1 - $value2 \n $people"

        button = findViewById(R.id.button2)
        button?.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    }

    companion object {
        private const val KEY1 = "key1"
        private const val KEY2 = "key2"
        private const val KEY3 = "key3"

        fun newIntent(
            context: Context,
            number: Int,
            name: String,
            people: People
        ): Intent = Intent(context, SecondActivity::class.java)
            .putExtra(KEY1, number)
            .putExtra(KEY2, name)
            .putExtra(KEY3, people)
    }
}