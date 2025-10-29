package com.example.myapplication.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class Product(
    val id: Int,
    val title: String,
    val description: String?= null,
    val price: Double? =null,
    val brand: String? = null,
    val rating: Double? = null,
    val thumbnail: String? = null
)