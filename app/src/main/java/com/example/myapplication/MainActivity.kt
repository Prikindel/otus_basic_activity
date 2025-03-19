package com.example.myapplication

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.util.Log
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.result.launch
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

//private const val SECOND_ACTIVITY_REQUEST_CODE = 123
const val RESULT_KEY = "result_key"

class MainActivity : AppCompatActivity() {

    private var button: Button? = null
    private var imageView: ImageView? = null

    private val permissionCamera = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        when {
            granted -> {
                // получили доступ к камере
                takePictures.launch()
            }
            !shouldShowRequestPermissionRationale(Manifest.permission.CAMERA) -> {
                Toast.makeText(this, "Нам нужен доступ к камере чтобы следить за тобой ночью", Toast.LENGTH_LONG).show()

                val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
                    data = Uri.fromParts("package", packageName, null)
                }
                startActivity(intent)
            }
            else -> {
                // Пользователь нажал не разрешать
                Toast.makeText(this, "Потом попробуешь еще раз", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private val multiPermission = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { result ->
        val isCamera = result[Manifest.permission.CAMERA]
        val isLocation = result[Manifest.permission.ACCESS_COARSE_LOCATION]

        Log.i("TAG", "isCamera: $isCamera, isLocation: $isLocation")
    }

    private val takePictures = registerForActivityResult(
        ActivityResultContracts.TakePicturePreview()
    ) { image ->
        imageView?.setImageBitmap(image)
    }

    private val takePictureUri = registerForActivityResult(
        ActivityResultContracts.GetContent()
    ) { image ->
        imageView?.setImageURI(image)
    }

    private val launcher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        val data = result.data
        val resultCode = result.resultCode

        if (resultCode == RESULT_OK && data != null) {
            val result = data.getStringExtra(RESULT_KEY) ?: "Это не то, что мы ожидали"
            Toast.makeText(this, result, Toast.LENGTH_SHORT).show()
        } else if (resultCode == RESULT_CANCELED) {
            Toast.makeText(this, "Ты просто вышел", Toast.LENGTH_SHORT).show()
        }
    }

    private val launcherMyContract = registerForActivityResult(
        ContractSecondActivity()
    ) { result ->
        Toast.makeText(this, "New $result", Toast.LENGTH_SHORT).show()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        button = findViewById(R.id.button)
        imageView = findViewById(R.id.imageView)

        button?.setOnClickListener {
            /*
//            val myIntent = openSecondIntent()
//            try {
//                startActivity(myIntent)
//            } catch (e: Exception) {
//                Toast.makeText(this, "Не удалось обработать intent", Toast.LENGTH_SHORT).show()
//            }

            // Старый способ
//            val secondActivityIntent = openSecondIntent()
//            startActivityForResult(secondActivityIntent, SECOND_ACTIVITY_REQUEST_CODE)
*/
            // Новый способ
//            launcherMyContract.launch(People("Vasya", 43, Address("Moscow", "Russia")))
            val intent = openSecondIntent()
            launcher.launch(intent)
        }

        findViewById<Button>(R.id.button_pictures)?.setOnClickListener {
            val isGrantedCamera = ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.CAMERA
            ) == PackageManager.PERMISSION_GRANTED

            if (isGrantedCamera) {
//                takePictures.launch()
            } else {
//                takePictureUri.launch("image/*")
//                permissionCamera.launch(Manifest.permission.CAMERA)
            }

            multiPermission.launch(
                arrayOf(
                    Manifest.permission.CAMERA,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                )
            )
        }
    }

    fun openSecondIntent(): Intent {
//        return Intent("SecondActivityIntent")
        return Intent(this, SecondActivity::class.java)
            .putExtra(SecondActivity.KEY1, "Bla bla bla")
            .putExtra(SecondActivity.KEY2, 123)
            .putExtra(SecondActivity.KEY3, People("Vasya Pupkin", 19, Address("Moscow", "Russia")))
//        return SecondActivity.newInstance(this, "Maxim", 29)
    }

    fun secondIntent() {
        val intent = Intent(this, SecondActivity::class.java)

        val bundle = Bundle()
        bundle.putString(SecondActivity.KEY1, "Bla bla bla")
        bundle.putInt(SecondActivity.KEY2, 123)

        intent.putExtra("key4", bundle)



        val b = intent.getBundleExtra("key4")
    }

    fun openBrowser(): Intent {
        return Intent(Intent.ACTION_VIEW, Uri.parse("https://otus.ru"))
    }

    fun openTel(): Intent {
        return Intent(Intent.ACTION_DIAL, Uri.parse("tel:89996665534"))
    }

    fun openMail(): Intent {
        return Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:android@otus.ru"))
            .setPackage("com.example.myapplication")
    }

    fun openMap(): Intent {
        return Intent(
            Intent.ACTION_VIEW,
            Uri.parse("geo:0,0?q=bar")
        ).setPackage("com.google.android.apps.maps")
    }

    // Старый способ
//    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
//        super.onActivityResult(requestCode, resultCode, data)
//        Log.i("TAG", "onActivityResult")
//
//        when(requestCode) {
//            SECOND_ACTIVITY_REQUEST_CODE -> {
//                if (resultCode == RESULT_OK && data != null) {
//                    val result = data.getStringExtra(RESULT_KEY) ?: "Это не то, что мы ожидали"
//                    Toast.makeText(this, result, Toast.LENGTH_SHORT).show()
//                } else if(resultCode == RESULT_CANCELED) {
//                    Toast.makeText(this, "Ты просто вышел", Toast.LENGTH_SHORT).show()
//                }
//            }
//        }
//    }
}