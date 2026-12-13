package com.ray.veader.utils.logging

import timber.log.Timber

/**
 * Custom Timber tree for production builds.
 * In debug builds, DebugTree is used.
 * In release builds, logs can be sent to crash reporting services.
 */
class ProductionTree : Timber.Tree() {

    override fun log(priority: Int, tag: String?, message: String, t: Throwable?) {
        // In production, you could integrate with Firebase Crashlytics here
        // For now, we just log to console in debug builds
        if (priority == LogLevel.ERROR.ordinal || priority == LogLevel.WARN.ordinal) {
            // Log to crash reporting service if available
            t?.let {
                // Crashlytics.logException(it)
            }
        }
    }

    private enum class LogLevel {
        VERBOSE, DEBUG, INFO, WARN, ERROR, ASSERT
    }
}
