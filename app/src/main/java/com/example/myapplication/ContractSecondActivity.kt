package com.example.myapplication

import android.app.Activity.RESULT_CANCELED
import android.app.Activity.RESULT_OK
import android.content.Context
import android.content.Intent
import androidx.activity.result.contract.ActivityResultContract

class ContractSecondActivity : ActivityResultContract<People, String>() {

    override fun createIntent(
        context: Context,
        input: People
    ): Intent = SecondActivity.newInstance(context, input)

    override fun parseResult(
        resultCode: Int,
        intent: Intent?
    ) = when (resultCode) {
        RESULT_OK -> intent?.getStringExtra(SecondActivity.RESULT_KEY) ?: "null"
        RESULT_CANCELED -> "Ты забыл шляпу"
        else -> "Что-то пошло не так"
    }

}