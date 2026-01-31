package com.example.tmsnext.presentation

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.example.tmsnext.domain.model.ShoppingItem
import com.example.tmsnext.domain.repository.ShoppingRepository
import com.example.tmsnext.domain.usecase.AddItemUseCase
import com.example.tmsnext.domain.usecase.UpdateItemUseCase

class ShoppingViewModel(
    private val addItemUseCase: AddItemUseCase,
    private val updateItemUseCase: UpdateItemUseCase,
    repository: ShoppingRepository
) : ViewModel() {

    val items: LiveData<List<ShoppingItem>> = repository.getItems()

    fun addItem(name: String) {
        if (name.isBlank()) return

        val item = ShoppingItem(
            id = System.currentTimeMillis(),
            name = name,
            isBought = false
        )

        addItemUseCase.execute(item)
    }

    fun toggleBought(item: ShoppingItem, isBought: Boolean) {
        val updated = item.copy(isBought = isBought)
        updateItemUseCase.execute(updated)
    }
}