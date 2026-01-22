package com.ray.veader.data.local.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "catalogs")
data class CatalogEntity(
    @PrimaryKey
    val id: String,
    val name: String,
    val description: String?,
    val createdDate: Long,
    val isUserDefined: Boolean
)
