package com.example.myapplication

import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {

    private var button: Button? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)
        Log.i(TAG, "call onCreate second")

        val key1 = intent.extras?.getString(KEY1, "Default") ?: "Def2"
        val key2 = intent.extras?.getString(KEY2, "def3")
        val people = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.extras?.getParcelable(KEY_PEOPLE, People::class.java)
        } else {
            intent.extras?.getParcelable<People>(KEY_PEOPLE)
        }

        findViewById<TextView>(R.id.text).setText(
            "${people?.name} - ${people?.age}"
        )

        button = findViewById(R.id.button2)
        button?.setOnClickListener {
            val result = findViewById<TextView>(R.id.editText).text.toString()

            if (result.isBlank()) {
                setResult(RESULT_CANCELED)
            } else {
                val intent = Intent().putExtra(RESULT_KEY, result)
                setResult(RESULT_OK, intent)
            }

            finish()
        }
    }

    companion object {
        private const val TAG = "SecondActivity"
        private const val KEY1 = "key1"
        private const val KEY2 = "key2"
        private const val KEY_PEOPLE = "people_key"

        const val RESULT_KEY = "result_key"

        fun newInstance(context: Context, key1: String, key2: String, people: People): Intent {
            val intent = Intent(context, SecondActivity::class.java)
            intent.putExtra(KEY1, key1)
            intent.putExtra(KEY2, key2)
            intent.putExtra(KEY_PEOPLE, people)
            return intent
        }

        fun newInstance(context: Context, people: People): Intent {
            val intent = Intent(context, SecondActivity::class.java)
            intent.putExtra(KEY_PEOPLE, people)
            return intent
        }
    }
}