package com.ext.permissionmanager

import androidx.fragment.app.FragmentActivity

class PermissionManager private constructor(
    private val activity: FragmentActivity
) {

    private val permissions = mutableListOf<String>()
    private var onGranted: (() -> Unit)? = null
    private var onDenied: ((List<String>) -> Unit)? = null
    private var onPermanentlyDenied: ((List<String>) -> Unit)? = null

    companion object {
        fun with(activity: FragmentActivity): PermissionManager {
            return PermissionManager(activity)
        }
    }

    fun permissions(vararg permissions: String): PermissionManager {
        this.permissions.addAll(permissions)
        return this
    }

    fun onGranted(block: () -> Unit): PermissionManager {
        onGranted = block
        return this
    }

    fun onDenied(block: (List<String>) -> Unit): PermissionManager {
        onDenied = block
        return this
    }

    fun onPermanentlyDenied(block: (List<String>) -> Unit): PermissionManager {
        onPermanentlyDenied = block
        return this
    }

    fun request() {
        PermissionRequest(
            activity = activity,
            permissions = permissions
        ).request { result ->

            when {
                result.permanentlyDenied.isNotEmpty() ->
                    onPermanentlyDenied?.invoke(result.permanentlyDenied)

                result.denied.isNotEmpty() ->
                    onDenied?.invoke(result.denied)

                else ->
                    onGranted?.invoke()
            }
        }
    }
}
