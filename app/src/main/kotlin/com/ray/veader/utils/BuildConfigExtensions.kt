package com.ray.veader.utils

import android.content.Context
import android.content.pm.PackageManager
import android.os.Build

/**
 * BuildConfig extensions for environment-specific behavior
 */
object BuildConfigExtensions {

    /**
     * Check if this is a debug build
     */
    val Context.isDebugBuild: Boolean
        get() = BuildConfig.DEBUG

    /**
     * Get the application version name
     */
    val Context.appVersionName: String
        get() = try {
            val packageInfo = packageManager.getPackageInfo(packageName, 0)
            packageInfo.versionName ?: "Unknown"
        } catch (e: PackageManager.NameNotFoundException) {
            "Unknown"
        }

    /**
     * Get the application version code
     */
    val Context.appVersionCode: Long
        get() = try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                val packageInfo = packageManager.getPackageInfo(packageName, 0)
                packageInfo.longVersionCode
            } else {
                @Suppress("DEPRECATION")
                val packageInfo = packageManager.getPackageInfo(packageName, 0)
                packageInfo.versionCode.toLong()
            }
        } catch (e: PackageManager.NameNotFoundException) {
            0L
        }

    /**
     * Check if Firebase Crashlytics is enabled
     * Set this based on your Firebase configuration
     */
    val isCrashlyticsEnabled: Boolean
        get() = !BuildConfig.DEBUG

    /**
     * Log level based on build type
     */
    val logLevel: Int
        get() = if (BuildConfig.DEBUG) {
            android.util.Log.DEBUG
        } else {
            android.util.Log.ERROR
        }
}

/**
 * Extension function to log with appropriate level based on build type
 */
fun Any.logD(message: String) {
    if (BuildConfig.DEBUG) {
        android.util.Log.d(this::class.java.simpleName, message)
    }
}

fun Any.logI(message: String) {
    if (BuildConfig.DEBUG) {
        android.util.Log.i(this::class.java.simpleName, message)
    }
}

fun Any.logE(message: String, throwable: Throwable? = null) {
    android.util.Log.e(this::class.java.simpleName, message, throwable)
}
