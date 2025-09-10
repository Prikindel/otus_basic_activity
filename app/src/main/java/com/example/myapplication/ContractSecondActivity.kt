package com.example.myapplication

import android.content.Context
import android.content.Intent
import androidx.activity.result.contract.ActivityResultContract
import androidx.appcompat.app.AppCompatActivity.RESULT_CANCELED
import androidx.appcompat.app.AppCompatActivity.RESULT_OK

class ContractSecondActivity : ActivityResultContract<People, String>() {

    override fun createIntent(context: Context, input: People): Intent {
        val intent = Intent(context, SecondActivity::class.java)
            .putExtra(SecondActivity.KEY3, input)
        return intent
    }

    override fun parseResult(resultCode: Int, intent: Intent?): String {
        return when (resultCode) {
            RESULT_OK -> intent?.getStringExtra(SecondActivity.RESULT_KEY) ?: "Данных нет"
            RESULT_CANCELED -> "Ты покинул нас"
            else -> "Что-то пошло не так"
        }
    }
}