package com.ray.veader.domain.models

data class Catalog(
    val id: String,
    val name: String,
    val description: String?,
    val createdDate: Long,
    val isUserDefined: Boolean
)
