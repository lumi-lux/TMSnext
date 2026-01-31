package com.example.tmsnext.data.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.tmsnext.domain.model.ShoppingItem
import com.example.tmsnext.domain.repository.ShoppingRepository

class ShoppingRepositoryImpl : ShoppingRepository {

    private val itemsLiveData = MutableLiveData<List<ShoppingItem>>(emptyList())

    override fun getItems(): LiveData<List<ShoppingItem>> = itemsLiveData

    override fun addItem(item: ShoppingItem) {
        val current = itemsLiveData.value.orEmpty()
        itemsLiveData.value = current + item
    }

    override fun updateItem(item: ShoppingItem) {
        val current = itemsLiveData.value.orEmpty()
        itemsLiveData.value = current.map {
            if (it.id == item.id) item else it
        }
    }
}