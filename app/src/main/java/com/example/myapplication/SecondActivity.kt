package com.example.myapplication

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.webkit.WebView
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.IntentCompat
import com.example.myapplication.databinding.ActivitySecondBinding

private const val TAG = "TAG"

class SecondActivity : AppCompatActivity() {

    private var button: Button? = null

    private val number: Int by lazy { intent.getIntExtra(KEY1, 0) }
    private val json: String by lazy { intent.getStringExtra(KEY2) ?: "{}" }
    private val people: People? by lazy {
        IntentCompat.getParcelableExtra(intent, KEY3, People::class.java)
    }

    private var _binding: ActivitySecondBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        setContentView(R.layout.activity_second)
        _binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)
        Log.i(TAG, "call onCreate second")

//        findViewById<WebView>(R.id.webview).loadUrl(intent.data?.host ?: "https://otus.ru")

//        Log.i(TAG, "Value by \'$KEY1\' is ${intent.getIntExtra(KEY1, 0)}")
//        Log.i(TAG, intent.getStringExtra(KEY2).orEmpty())

        findViewById<TextView>(R.id.text).run {
            text = people.toString()
            if (people != null && people!!.age >= 18) {
                this.setTextColor(resources.getColor(android.R.color.holo_green_dark))
            } else {
                this.setTextColor(resources.getColor(android.R.color.holo_red_dark))
            }
        }

//        button = findViewById(R.id.button2)
        binding.button2.setOnClickListener {
//            val intent = Intent(this, MainActivity::class.java)
//            startActivity(intent)
//            val result = findViewById<EditText>(R.id.result_info_et).text.toString()
            val result = binding.resultInfoEt.text.toString()
            if (result.isNotBlank()) {
                val intent = Intent().putExtra(RESULT_KEY, result)
                setResult(RESULT_OK, intent)
            } else {
                setResult(RESULT_CANCELED)
            }
            finish()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }

    companion object {
        const val KEY1 = "key1"
        const val KEY2 = "key2"
        const val KEY3 = "key3"

        const val RESULT_KEY = "vasya_pupkin"

        fun newIntent(
            context: Context,
            number: Int,
            json: String
        ): Intent = Intent(context, SecondActivity::class.java)
            .putExtra(KEY1, number)
            .putExtra(KEY2, json)
    }
}