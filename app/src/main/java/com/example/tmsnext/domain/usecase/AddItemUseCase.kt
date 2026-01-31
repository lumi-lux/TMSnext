package com.example.tmsnext.domain.usecase

import com.example.tmsnext.domain.model.ShoppingItem
import com.example.tmsnext.domain.repository.ShoppingRepository

class AddItemUseCase(
    private val repository: ShoppingRepository
) {
    fun execute(item: ShoppingItem) {
        repository.addItem(item)
    }
}