package com.ext.permissionmanager

import androidx.fragment.app.FragmentActivity
import androidx.fragment.app.Fragment


class PermissionManager private constructor(
    private val activity: FragmentActivity
) {

    private val permissions = mutableListOf<String>()
    private var onGranted: (() -> Unit)? = null
    private var onDenied: ((List<String>) -> Unit)? = null
    private var onPermanentlyDenied: ((List<String>) -> Unit)? = null
    private var onOpenSettings: (() -> Unit)? = null


    companion object {
        fun with(activity: FragmentActivity): PermissionManager {
            return PermissionManager(activity)
        }
        fun with(fragment: Fragment): PermissionManager {
            return PermissionManager(fragment.requireActivity())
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
                result.permanentlyDenied.isNotEmpty() -> {
                    onPermanentlyDenied?.invoke(result.permanentlyDenied)
                    onOpenSettings?.invoke()
                }

                result.denied.isNotEmpty() ->
                    onDenied?.invoke(result.denied)

                else ->
                    onGranted?.invoke()
            }

        }
    }
    fun onOpenSettings(block: () -> Unit): PermissionManager {
        onOpenSettings = block
        return this
    }

}
