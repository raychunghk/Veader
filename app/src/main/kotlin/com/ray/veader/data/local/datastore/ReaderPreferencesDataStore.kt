package com.ray.veader.data.local.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ReaderPreferencesDataStore @Inject constructor(
    private val dataStore: DataStore<Preferences>
) {
    private object PreferencesKeys {
        val FONT_SIZE = intPreferencesKey("font_size")
        val BACKGROUND_COLOR = stringPreferencesKey("background_color")
        val TEXT_COLOR = stringPreferencesKey("text_color")
        val FONT_FAMILY = stringPreferencesKey("font_family")
        val BRIGHTNESS = intPreferencesKey("brightness")
        val LOCALE = stringPreferencesKey("locale")
        val DARK_MODE = booleanPreferencesKey("dark_mode")
        val ORIENTATION_PORTRAIT = booleanPreferencesKey("orientation_portrait")
        val LINE_SPACING = intPreferencesKey("line_spacing")
        val THEME_NAME = stringPreferencesKey("theme_name")
    }

    val fontSize: Flow<Int> = dataStore.data.map { preferences ->
        preferences[PreferencesKeys.FONT_SIZE] ?: 16
    }

    val backgroundColor: Flow<String> = dataStore.data.map { preferences ->
        preferences[PreferencesKeys.BACKGROUND_COLOR] ?: "#FFFFFF"
    }

    val textColor: Flow<String> = dataStore.data.map { preferences ->
        preferences[PreferencesKeys.TEXT_COLOR] ?: "#000000"
    }

    val fontFamily: Flow<String> = dataStore.data.map { preferences ->
        preferences[PreferencesKeys.FONT_FAMILY] ?: "default"
    }

    val brightness: Flow<Int> = dataStore.data.map { preferences ->
        preferences[PreferencesKeys.BRIGHTNESS] ?: 100
    }

    val locale: Flow<String> = dataStore.data.map { preferences ->
        preferences[PreferencesKeys.LOCALE] ?: "en"
    }

    val darkMode: Flow<Boolean> = dataStore.data.map { preferences ->
        preferences[PreferencesKeys.DARK_MODE] ?: false
    }

    val orientationPortrait: Flow<Boolean> = dataStore.data.map { preferences ->
        preferences[PreferencesKeys.ORIENTATION_PORTRAIT] ?: true
    }

    val lineSpacing: Flow<Int> = dataStore.data.map { preferences ->
        preferences[PreferencesKeys.LINE_SPACING] ?: 1
    }

    val themeName: Flow<String> = dataStore.data.map { preferences ->
        preferences[PreferencesKeys.THEME_NAME] ?: "default"
    }

    suspend fun setFontSize(size: Int) {
        dataStore.edit { preferences ->
            preferences[PreferencesKeys.FONT_SIZE] = size
        }
    }

    suspend fun setBackgroundColor(color: String) {
        dataStore.edit { preferences ->
            preferences[PreferencesKeys.BACKGROUND_COLOR] = color
        }
    }

    suspend fun setTextColor(color: String) {
        dataStore.edit { preferences ->
            preferences[PreferencesKeys.TEXT_COLOR] = color
        }
    }

    suspend fun setFontFamily(fontFamily: String) {
        dataStore.edit { preferences ->
            preferences[PreferencesKeys.FONT_FAMILY] = fontFamily
        }
    }

    suspend fun setBrightness(brightness: Int) {
        dataStore.edit { preferences ->
            preferences[PreferencesKeys.BRIGHTNESS] = brightness
        }
    }

    suspend fun setLocale(locale: String) {
        dataStore.edit { preferences ->
            preferences[PreferencesKeys.LOCALE] = locale
        }
    }

    suspend fun setDarkMode(enabled: Boolean) {
        dataStore.edit { preferences ->
            preferences[PreferencesKeys.DARK_MODE] = enabled
        }
    }

    suspend fun setOrientationPortrait(enabled: Boolean) {
        dataStore.edit { preferences ->
            preferences[PreferencesKeys.ORIENTATION_PORTRAIT] = enabled
        }
    }

    suspend fun setLineSpacing(spacing: Int) {
        dataStore.edit { preferences ->
            preferences[PreferencesKeys.LINE_SPACING] = spacing
        }
    }

    suspend fun setThemeName(themeName: String) {
        dataStore.edit { preferences ->
            preferences[PreferencesKeys.THEME_NAME] = themeName
        }
    }

    suspend fun clearAll() {
        dataStore.edit { preferences ->
            preferences.clear()
        }
    }
}
