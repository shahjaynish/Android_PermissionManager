package com.ext.android_permissionmanager

import android.Manifest
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.ext.permissionmanager.PermissionManager

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        PermissionManager.with(this)
            .permissions(
                Manifest.permission.CAMERA,
                Manifest.permission.READ_CONTACTS
            )
            .onGranted {
                toast("All permissions granted")
            }
            .onDenied { denied ->
                toast("Denied: $denied")
            }
            .onPermanentlyDenied { blocked ->
                toast("Blocked: $blocked")
            }
            .request()
    }

    private fun toast(msg: String) {
        android.widget.Toast.makeText(this, msg, android.widget.Toast.LENGTH_SHORT).show()
    }
}