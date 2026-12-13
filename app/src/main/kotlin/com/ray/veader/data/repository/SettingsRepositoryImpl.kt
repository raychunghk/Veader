package com.ray.veader.data.repository

import com.ray.veader.data.local.datastore.ReaderPreferencesDataStore
import com.ray.veader.domain.models.ReaderSettings
import com.ray.veader.domain.repositories.SettingsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Placeholder implementation of SettingsRepository.
 * Uses DataStore for persistent storage.
 */
@Singleton
class SettingsRepositoryImpl @Inject constructor(
    private val dataStore: ReaderPreferencesDataStore
) : SettingsRepository {

    override val fontSize: Flow<Int> = dataStore.fontSize

    override val backgroundColor: Flow<String> = dataStore.backgroundColor

    override val textColor: Flow<String> = dataStore.textColor

    override val fontFamily: Flow<String> = dataStore.fontFamily

    override val brightness: Flow<Int> = dataStore.brightness

    override val locale: Flow<String> = dataStore.locale

    override val darkMode: Flow<Boolean> = dataStore.darkMode

    override val orientationPortrait: Flow<Boolean> = dataStore.orientationPortrait

    override val lineSpacing: Flow<Int> = dataStore.lineSpacing

    override val themeName: Flow<String> = dataStore.themeName

    override suspend fun setFontSize(size: Int) {
        dataStore.setFontSize(size)
    }

    override suspend fun setBackgroundColor(color: String) {
        dataStore.setBackgroundColor(color)
    }

    override suspend fun setTextColor(color: String) {
        dataStore.setTextColor(color)
    }

    override suspend fun setFontFamily(fontFamily: String) {
        dataStore.setFontFamily(fontFamily)
    }

    override suspend fun setBrightness(brightness: Int) {
        dataStore.setBrightness(brightness)
    }

    override suspend fun setLocale(locale: String) {
        dataStore.setLocale(locale)
    }

    override suspend fun setDarkMode(enabled: Boolean) {
        dataStore.setDarkMode(enabled)
    }

    override suspend fun setOrientationPortrait(enabled: Boolean) {
        dataStore.setOrientationPortrait(enabled)
    }

    override suspend fun setLineSpacing(spacing: Int) {
        dataStore.setLineSpacing(spacing)
    }

    override suspend fun setThemeName(themeName: String) {
        dataStore.setThemeName(themeName)
    }

    override suspend fun clearAll() {
        dataStore.clearAll()
    }
}
