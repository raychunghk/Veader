package com.ray.veader.domain.models

data class Book(
    val id: String,
    val title: String,
    val author: String?,
    val filePath: String,
    val fileType: FileType,
    val catalogId: String?,
    val wordCount: Int,
    val language: String,
    val createdDate: Long,
    val lastReadDate: Long?,
    val isFavorite: Boolean
)

enum class FileType {
    EPUB,
    PDF,
    TXT,
    PALMDOG
}
