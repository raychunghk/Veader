package com.ray.veader.domain.repositories

import com.ray.veader.domain.models.ReaderSettings
import kotlinx.coroutines.flow.Flow

interface SettingsRepository {
    val fontSize: Flow<Int>
    val backgroundColor: Flow<String>
    val textColor: Flow<String>
    val fontFamily: Flow<String>
    val brightness: Flow<Int>
    val locale: Flow<String>
    val darkMode: Flow<Boolean>
    val orientationPortrait: Flow<Boolean>
    val lineSpacing: Flow<Int>
    val themeName: Flow<String>

    suspend fun setFontSize(size: Int)
    suspend fun setBackgroundColor(color: String)
    suspend fun setTextColor(color: String)
    suspend fun setFontFamily(fontFamily: String)
    suspend fun setBrightness(brightness: Int)
    suspend fun setLocale(locale: String)
    suspend fun setDarkMode(enabled: Boolean)
    suspend fun setOrientationPortrait(enabled: Boolean)
    suspend fun setLineSpacing(spacing: Int)
    suspend fun setThemeName(themeName: String)
    suspend fun clearAll()
}
