package com.example.tmsnext.domain.repository

import androidx.lifecycle.LiveData
import com.example.tmsnext.domain.model.ShoppingItem

interface ShoppingRepository {
    fun getItems(): LiveData<List<ShoppingItem>>
    fun addItem(item: ShoppingItem)
    fun updateItem(item: ShoppingItem)
}