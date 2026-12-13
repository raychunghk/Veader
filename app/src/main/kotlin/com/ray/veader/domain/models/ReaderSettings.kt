package com.ray.veader.domain.models

data class ReaderSettings(
    val fontSize: Int = 16,
    val backgroundColor: String = "#FFFFFF",
    val textColor: String = "#000000",
    val fontFamily: String = "default",
    val brightness: Int = 100,
    val locale: String = "en",
    val darkMode: Boolean = false,
    val orientationPortrait: Boolean = true,
    val lineSpacing: Int = 1,
    val themeName: String = "default"
)
