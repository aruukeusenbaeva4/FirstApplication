package com.example.firstapplication.data.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

data class CartRequestDto(
    @SerialName("userId") val userId: Int = 1,
    @SerialName("date") val date: String = "2025-12-09",
    @SerialName("products") val products: List<CartProductDto>
)

@Serializable
data class CartProductDto(
    @SerialName("productId") val productId: Int,
    @SerialName("quantity") val quantity: Int,
)

@Serializable
data class CartResponseDto(
    @SerialName("id") val id: Int
)