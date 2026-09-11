package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class StartActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_start)
        findViewById<Button>(R.id.main_activity_old).setOnClickListener {
            openOldActivity()
        }
        findViewById<Button>(R.id.main_activity_new).setOnClickListener {
            openNewActivity()
        }
        findViewById<Button>(R.id.main_activity_permission).setOnClickListener {
            openPermissionActivity()
        }
    }

    private fun openOldActivity() {
        val intent = Intent(this, MainActivityOld::class.java)
        startActivity(intent)
    }

    private fun openNewActivity() {
        val intent = Intent(this, MainActivityNew::class.java)
        startActivity(intent)
    }

    private fun openPermissionActivity() {
        val intent = Intent(this, MainActivityPermission::class.java)
        startActivity(intent)
    }

}