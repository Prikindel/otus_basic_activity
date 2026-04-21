package com.example.myapplication

import android.app.Activity.RESULT_CANCELED
import android.app.Activity.RESULT_OK
import android.content.Context
import android.content.Intent
import androidx.activity.result.contract.ActivityResultContract
import com.example.myapplication.SecondActivity.Companion.RESULT_KEY

class ContractSecondActivity : ActivityResultContract<People, String>() {
    override fun createIntent(
        context: Context,
        input: People
    ): Intent {
//        return Intent(context, SecondActivity::class.java)
        return SecondActivity.newIntent(context, input)
    }

    override fun parseResult(
        resultCode: Int,
        intent: Intent?
    ): String {
        return when (resultCode) {
            RESULT_OK -> intent?.getStringExtra(RESULT_KEY) ?: "Данных нет"
            RESULT_CANCELED -> "Ты просто вышел"
            else -> "Что-то пошло не так"
        }
    }
}