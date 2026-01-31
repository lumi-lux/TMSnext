package com.example.tmsnext.domain.model


data class ShoppingItem(
    val id: Long,
    val name: String,
    val isBought: Boolean = false
)