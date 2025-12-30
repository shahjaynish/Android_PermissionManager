package com.ext.permissionmanager

import android.content.pm.PackageManager
import android.os.Bundle
import androidx.fragment.app.Fragment

class PermissionFragment : Fragment() {

    private var callback: ((PermissionResult) -> Unit)? = null
    private lateinit var permissions: Array<String>

    fun request(
        permissions: Array<String>,
        callback: (PermissionResult) -> Unit
    ) {
        this.permissions = permissions
        this.callback = callback
        requestPermissions(permissions, 1001)
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        val granted = mutableListOf<String>()
        val denied = mutableListOf<String>()
        val permanentlyDenied = mutableListOf<String>()

        permissions.forEachIndexed { index, permission ->
            if (grantResults[index] == PackageManager.PERMISSION_GRANTED) {
                granted.add(permission)
            } else {
                if (!shouldShowRequestPermissionRationale(permission)) {
                    permanentlyDenied.add(permission)
                } else {
                    denied.add(permission)
                }
            }
        }

        callback?.invoke(
            PermissionResult(granted, denied, permanentlyDenied)
        )
    }
}
