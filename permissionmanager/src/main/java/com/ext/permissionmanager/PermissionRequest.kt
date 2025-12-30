package com.ext.permissionmanager

import androidx.fragment.app.FragmentActivity

internal class PermissionRequest(
    private val activity: FragmentActivity,
    private val permissions: List<String>
) {

    fun request(callback: (PermissionResult) -> Unit) {

        val granted = mutableListOf<String>()
        val toRequest = mutableListOf<String>()

        permissions.forEach { permission ->
            if (activity.checkSelfPermission(permission) ==
                android.content.pm.PackageManager.PERMISSION_GRANTED
            ) {
                granted.add(permission)
            } else {
                toRequest.add(permission)
            }
        }

        // ✅ All permissions already granted
        if (toRequest.isEmpty()) {
            callback(
                PermissionResult(
                    granted = granted,
                    denied = emptyList(),
                    permanentlyDenied = emptyList()
                )
            )
            return
        }

        val fragmentManager = activity.supportFragmentManager

        val fragment = fragmentManager.findFragmentByTag(FRAGMENT_TAG) as? PermissionFragment
            ?: PermissionFragment().also {
                fragmentManager.beginTransaction()
                    .add(it, FRAGMENT_TAG)
                    .commitNow()
            }

        fragment.request(
            permissions = toRequest.toTypedArray()
        ) { result ->
            callback(
                PermissionResult(
                    granted = granted + result.granted,
                    denied = result.denied,
                    permanentlyDenied = result.permanentlyDenied
                )
            )
        }
    }



    companion object {
        private const val FRAGMENT_TAG = "PermissionManagerFragment"
    }
}
