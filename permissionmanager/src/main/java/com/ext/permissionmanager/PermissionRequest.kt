package com.ext.permissionmanager

import androidx.fragment.app.FragmentActivity

internal class PermissionRequest(
    private val activity: FragmentActivity,
    private val permissions: List<String>
) {

    fun request(callback: (PermissionResult) -> Unit) {
        val fragment = PermissionFragment()

        activity.supportFragmentManager
            .beginTransaction()
            .add(fragment, FRAGMENT_TAG)
            .commitNow()

        fragment.request(
            permissions = permissions.toTypedArray(),
            callback = callback
        )
    }

    companion object {
        private const val FRAGMENT_TAG = "PermissionManagerFragment"
    }
}
