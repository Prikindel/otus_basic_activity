package com.example.myapplication

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.result.ActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.result.launch
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.example.myapplication.SecondActivity.Companion.KEY1
import com.example.myapplication.SecondActivity.Companion.KEY2
import com.example.myapplication.SecondActivity.Companion.KEY3

//private const val SECOND_ACTIVITY_REQUEST_CODE = 123

class MainActivity : AppCompatActivity() {

    private var button: Button? = null

    private val launcherPermissionCamera = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        when {
            granted -> {
                // ура, у нас есть доступ
                launcherGetPicture.launch()
            }
            !shouldShowRequestPermissionRationale(Manifest.permission.CAMERA) -> {
                Toast.makeText(this, "Нам нужен доступ к камере, чтобы следить за тобой по ночам", Toast.LENGTH_SHORT).show()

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

    private val launcherGetMultiPermissions = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { result ->
        val isCameraGranted = result[Manifest.permission.CAMERA]
        val isLocation = result[Manifest.permission.ACCESS_COARSE_LOCATION]

        Toast.makeText(this, "camera: $isCameraGranted; location: $isLocation", Toast.LENGTH_SHORT).show()
    }

    private val launcherSecondActivity = registerForActivityResult(
        ContractSecondActivity(),
//        ActivityResultContracts.StartActivityForResult(),
//        ::handleResultFromSecondActivity
    ) { result ->
        Toast.makeText(this, result, Toast.LENGTH_SHORT).show()
    }

    private val launcherGetPicture = registerForActivityResult(
        ActivityResultContracts.TakePicturePreview()
    ) { result ->
        findViewById<ImageView>(R.id.image_view).setImageBitmap(result)
    }

    private val launcherGetUtiPicture = registerForActivityResult(
        ActivityResultContracts.GetContent()
    ) { image ->
        findViewById<ImageView>(R.id.image_view).setImageURI(image)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        button = findViewById(R.id.button)

        button?.setOnClickListener {
            val intent = Intent(this, SecondActivity::class.java)
            try {
//                startActivity(intent)
//                startActivityForResult(intent, SECOND_ACTIVITY_REQUEST_CODE)
//                launcherSecondActivity.launch(intent)
                launcherSecondActivity.launch(
                    People(
                        name = "Maxim",
                        age = 20,
                        address = Address("Moscow", "Russia"),
                        list = emptyList()
                    )
                )
            } catch (e: Exception) {
                Toast.makeText(
                    this,
                    "Не удалось обработать Intent",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        findViewById<Button>(R.id.button_picture).setOnClickListener {
//            launcherGetPicture.launch()
//            launcherGetUtiPicture.launch("image/*")
            val isGrantedCamera = ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.CAMERA
            ) == PackageManager.PERMISSION_GRANTED
//            if (isGrantedCamera) {
//                launcherGetPicture.launch()
//            } else {
//                launcherPermissionCamera.launch(Manifest.permission.CAMERA)
//            }

            launcherGetMultiPermissions.launch(
                arrayOf(
                    Manifest.permission.CAMERA,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                )
            )
        }
    }

    fun openSecondIntent(): Intent {
        val people = People("Maxim", 20, Address("Moscow", "Russia"))
//        return SecondActivity.newIntent(this, 10, "{\"value2\":10}")
        return Intent(this, SecondActivity::class.java)
            .putExtra(KEY1, 10)
            .putExtra(KEY2, "{\"value2\":10}")
            .putExtra(KEY3, people)
//        return Intent("SecondActivityIntent")
    }

    private fun handleResultFromSecondActivity(result: ActivityResult?) {
        val data = result?.data
        val resultCode = result?.resultCode

        when (resultCode) {
            RESULT_OK -> {
                val resultD = data?.getStringExtra(SecondActivity.RESULT_KEY) ?: "Данных нет"
                Toast.makeText(this, resultD, Toast.LENGTH_SHORT).show()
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
//
////        Log.i("TAG", "requestCode $requestCode, resultCode $resultCode, data $data")
//
//        when (requestCode) {
//            SECOND_ACTIVITY_REQUEST_CODE -> {
//                when (resultCode) {
//                    RESULT_OK -> {
//                        val result = data?.getStringExtra(SecondActivity.RESULT_KEY) ?: "Данных нет"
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
        return Intent(Intent.ACTION_VIEW, Uri.parse("https://otus.ru"))
    }

    fun openTel(): Intent {
        val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:89998008080"))
        return intent
    }

    fun openMail(): Intent {
        return Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:android@otus.ru"))
    }

    fun openMap(): Intent {
        return Intent(Intent.ACTION_VIEW, Uri.parse("geo:0,0?q=bar"))
            .setPackage("com.google.android.apps.maps")
    }

}