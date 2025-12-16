package com.eduard034.models

import kotlinx.serialization.Serializable

@Serializable
data class Author(
    val id: Int, 
    val name: String,
    val nationality: String? = null
)