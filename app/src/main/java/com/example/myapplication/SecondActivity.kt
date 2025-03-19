package com.example.myapplication

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.IntentCompat

private const val TAG = "TAG"

class SecondActivity : AppCompatActivity() {

    private var button: Button? = null

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)
        Log.i(TAG, "call onCreate second")

//        val value1 = intent.extras?.getString(KEY1)
//        val value2 = intent.extras?.getInt(KEY2, 111)
//        val value3 = intent.extras?.getSerializable(KEY3) as People
//        val value3 = intent.extras?.getParcelable<People>(KEY3) as People
//        val value3: People? = IntentCompat.getParcelableExtra(intent, KEY3, People::class.java)
        val people = intent.extras?.getParcelable<People>(ContractSecondActivity.KEY_PEOPLE)

        findViewById<TextView>(R.id.text).text = //"$value1 $value2\n" +
                "${people?.name} ${people?.age}"

        button = findViewById(R.id.button2)
        button?.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }

        findViewById<Button>(R.id.back)?.setOnClickListener {
            val result = findViewById<EditText>(R.id.result_info_et).text.toString()

            if (result.isNotBlank()) {
                val intent = Intent().putExtra(RESULT_KEY, result)
//                val intent = Intent().putExtra(ContractSecondActivity.RESULT_KEY, result)
                setResult(RESULT_OK, intent)
            } else {
                setResult(RESULT_CANCELED)
            }
            finish()
        }
    }

    override fun onBackPressed() {
        super.onBackPressed()
        setResult(RESULT_CANCELED)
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
//        private const val KEY1 = "key1"
//        private const val KEY2 = "key2"
        const val KEY1 = "key1"
        const val KEY2 = "key2"
        const val KEY3 = "key3"

        fun newInstance(context: Context, value: String, age: Int) =
            Intent(context, SecondActivity::class.java)
                .putExtra(KEY1, value)
                .putExtra(KEY2, age)
    }
}