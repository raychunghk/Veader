package com.ray.veader.domain.models

data class Bookmark(
    val id: String,
    val bookId: String,
    val chapterId: String?,
    val pageNumber: Int,
    val position: Int,
    val timestamp: Long,
    val userNotes: String?
)
