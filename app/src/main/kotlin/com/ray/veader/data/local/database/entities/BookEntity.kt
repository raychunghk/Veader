package com.ray.veader.data.local.database.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "books",
    foreignKeys = [
        ForeignKey(
            entity = CatalogEntity::class,
            parentColumns = ["id"],
            childColumns = ["catalogId"],
            onDelete = ForeignKey.SET_NULL
        )
    ],
    indices = [Index(value = ["catalogId"])]
)
data class BookEntity(
    @PrimaryKey
    val id: String,
    val title: String,
    val author: String?,
    val filePath: String,
    val fileType: String, // EPUB, PDF, TXT, PALMDOG
    val catalogId: String?,
    val wordCount: Int,
    val language: String,
    val createdDate: Long,
    val lastReadDate: Long?,
    val isFavorite: Boolean
)
