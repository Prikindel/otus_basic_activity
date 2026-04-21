package com.example.myapplication

import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.content.pm.ResolveInfo
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.util.Log
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.result.ActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.result.launch
import androidx.activity.result.registerForActivityResult
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.net.toUri

//private const val SECOND_ACTIVITY_REQUEST_CODE = 123
//const val RESULT_KEY = "result_key"

class MainActivity : AppCompatActivity() {

    private var button: Button? = null

    private val launcherPermissionCamera = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        when {
            granted -> {
                // Ура!!! У нас есть доступ
                launcherGetPicture.launch()
            }
            !shouldShowRequestPermissionRationale(Manifest.permission.CAMERA) -> {
                Toast.makeText(this, "Нам очень нужно ваше разрешение, иначе умрут котики", Toast.LENGTH_SHORT).show()

                val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
                    data = Uri.fromParts("package", packageName, null)
                }
                startActivity(intent)
            }
            else -> {
                Toast.makeText(this, "Потом попробуешь еще раз", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private val launcherMultiplePermission = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { result ->
        val isCameraGranted = result[Manifest.permission.CAMERA]
        val isLocation = result[Manifest.permission.ACCESS_COARSE_LOCATION]

        Toast.makeText(this, "isCamera $isCameraGranted, isLocation $isLocation", Toast.LENGTH_SHORT).show()
    }

    private val launcherGetPicture = registerForActivityResult(
        ActivityResultContracts.TakePicturePreview()
    ) { bitmap ->
        findViewById<ImageView>(R.id.image_view)
            .setImageBitmap(bitmap)
    }

    private val launcherContractSecondActivity = registerForActivityResult(
        ContractSecondActivity(),
    ) { result ->
        Toast.makeText(this, result, Toast.LENGTH_SHORT).show()
    }

    private val launcherSecondActivity = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult(),
        ::handleResultSecondActivity
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        button = findViewById(R.id.button)

//        println(getGeoIntentPackageNames(this))

        button?.setOnClickListener {
            try {
//                val intent = openSecondIntent()
                launcherContractSecondActivity.launch(People("Vasya", 15))
//                launcherSecondActivity.launch(intent)
//                startActivityForResult(intent, SECOND_ACTIVITY_REQUEST_CODE)
//                startActivity(intent)
            } catch (e: Exception) {
                Log.e("TAG", e.message.toString())
                Toast.makeText(this, e.message, Toast.LENGTH_SHORT).show()
            }
        }

        findViewById<Button>(R.id.button_picture)?.setOnClickListener {
//            launcherGetPicture.launch()
            val isGrantedCamera = ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.CAMERA
            ) == PackageManager.PERMISSION_GRANTED
            Log.i("TAG", "isGrantedCamera $isGrantedCamera")
//            if (isGrantedCamera) launcherGetPicture.launch()
//            else launcherPermissionCamera.launch(Manifest.permission.CAMERA)
            launcherMultiplePermission.launch(
                arrayOf(
                    Manifest.permission.CAMERA,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                )
            )
        }
    }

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
        )
    }

    private fun handleResultSecondActivity(result: ActivityResult) {
        when (result.resultCode) {
            RESULT_OK -> {
                val result = result.data?.getStringExtra(SecondActivity.RESULT_KEY) ?: "Данных нет"
                Toast.makeText(this, result, Toast.LENGTH_SHORT).show()
            }

            RESULT_CANCELED -> {
                Toast.makeText(this, "Ты просто вышел", Toast.LENGTH_SHORT).show()
            }

            else -> {
                Toast.makeText(this, "Что-то пошло не так", Toast.LENGTH_SHORT).show()
            }
        }
    }

//    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
//        super.onActivityResult(requestCode, resultCode, data)
////        Log.i("TAG", "requestCode $requestCode, resultCode $resultCode, data $data")
//
//        when (requestCode) {
//            SECOND_ACTIVITY_REQUEST_CODE -> {
//                when (resultCode) {
//                    RESULT_OK -> {
//                        val result = data?.getStringExtra(RESULT_KEY) ?: "Данных нет"
//                        Toast.makeText(this, result, Toast.LENGTH_SHORT).show()
//                    }
//                    RESULT_CANCELED -> {
//                        Toast.makeText(this, "Ты просто вышел", Toast.LENGTH_SHORT).show()
//                    }
//                    else -> {
//                        Toast.makeText(this, "Что-то пошло не так", Toast.LENGTH_SHORT).show()
//                    }
//                }
//            }
//        }
//    }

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