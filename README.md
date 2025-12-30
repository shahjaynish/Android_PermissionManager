## Android PermissionManager (Kotlin)
[![Kotlin](https://img.shields.io/badge/Kotlin-1.9-blue?logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![License: MIT](https://img.shields.io/badge/License-MIT-green)](LICENSE)
[![API](https://img.shields.io/badge/API-24%2B-orange)](#)
---

A simple, lightweight, and lifecycle-safe Android Permission Manager library written in Kotlin, designed to handle runtime permissions cleanly and professionally.

This library helps you:

- Request single or multiple permissions
- Handle granted / denied / permanently denied states
- Avoid duplicate permission dialogs
- Support Activity & Fragment
- Redirect users to App Settings when needed

### Features

- Request single or multiple permissions
- Handles already-granted permissions automatically
- Detects permanently denied permissions (Don't ask again)
- Supports Activity & Fragment
- Lifecycle-safe (uses invisible Fragment)
- No UI forced (you control dialogs & UX)
- Compatible with Android 6.0+ (API 23+)
- Clean, fluent API

---

### Preview

```kotlin
PermissionManager.with(this)
    .permissions(
        Manifest.permission.CAMERA,
        Manifest.permission.READ_CONTACTS
    )
    .onGranted {
        // All permissions granted
    }
    .onDenied { deniedPermissions ->
        // User denied permissions
    }
    .onPermanentlyDenied { blockedPermissions ->
        // User selected "Don't ask again"
    }
    .request()
```

---

## Installation (JitPack)

### 1️⃣ Add JitPack to your **root `settings.gradle` or `build.gradle`**

```gradle
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        maven { url 'https://jitpack.io' }
    }
}
```
### Add Dependency
```
dependencies {
	        implementation 'com.github.Excelsior-Technologies-Community:Android_PermissionManager:1.0.0'
	}
```

---

### Usage

**Declare Permissions (Important)**

Permissions must be declared in your app’s AndroidManifest.xml.

```xml
<uses-permission android:name="android.permission.CAMERA"/>
<uses-permission android:name="android.permission.READ_CONTACTS"/>
```

**Request Permissions from an Activity**
```kotlin
PermissionManager.with(this)
    .permissions(Manifest.permission.CAMERA)
    .onGranted {
        // Permission granted
    }
    .onDenied {
        // Permission denied
    }
    .onPermanentlyDenied {
        // Permission permanently denied
    }
    .request()
```

**Request Permissions from a Fragment**
```kotlin
PermissionManager.with(this)
    .permissions(Manifest.permission.RECORD_AUDIO)
    .onGranted {
        // Permission granted
    }
    .request()
```

If all requested permissions are already granted,
👉 onGranted() is called immediately and no system dialog is shown.

- No extra work needed
- Automatically handled by the library

**Handle Denied Permissions**
```kotlin
.onDenied { deniedPermissions ->
    Toast.makeText(
        this,
        "Denied: $deniedPermissions",
        Toast.LENGTH_SHORT
    ).show()
}
```

**Handle Permanently Denied Permissions (Recommended UX)**
```kotlin
.onPermanentlyDenied {
    showPermissionSettingsDialog()
}
```

```kotlin
private fun showPermissionSettingsDialog() {
    AlertDialog.Builder(this)
        .setTitle("Permission Required")
        .setMessage("Please enable permission from app settings")
        .setPositiveButton("Open Settings") { _, _ ->
            PermissionUtils.openAppSettings(this)
        }
        .setNegativeButton("Cancel", null)
        .show()
}
```

---

### Best Practices

- Request permissions only when needed
- Request 1–3 permissions at a time
- Explain why permission is needed before requesting
- Redirect to settings only for permanently denied permissions

---

### License

```
MIT License

Copyright (c) 2025 Excelsior Technologies 

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
```





