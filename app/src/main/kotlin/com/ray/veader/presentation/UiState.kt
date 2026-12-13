package com.ray.veader.presentation

/**
 * Sealed class representing UI states for screens.
 */
sealed class UiState<out T> {
    data object Loading : UiState<Nothing>()
    data class Loaded<T>(val data: T) : UiState<T>()
    data class Error(val message: String, val throwable: Throwable? = null) : UiState<Nothing>()
}

/**
 * Extension to check if state is loading
 */
val <T> UiState<T>.isLoading: Boolean
    get() = this is UiState.Loading

/**
 * Extension to get data or null
 */
fun <T> UiState<T>.getOrNull(): T? = (this as? UiState.Loaded)?.data
