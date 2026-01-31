package com.example.tmsnext.presentation

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tmsnext.domain.model.LoadItem
import com.example.tmsnext.domain.model.LoadState
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.random.Random

class LoadViewModel : ViewModel() {

    private val _items = MutableLiveData<List<LoadItem>>(emptyList())
    val items: LiveData<List<LoadItem>> = _items

    fun startLoad() {
        val id = System.currentTimeMillis()

        // добавляем LOADING
        _items.value = _items.value!! + LoadItem(
            id = id,
            state = LoadState.Loading
        )

        viewModelScope.launch {
            delay(2000)

            val result = if (Random.nextBoolean()) {
                LoadState.Success("Данные загружены")
            } else {
                LoadState.Error("Ошибка загрузки")
            }

            _items.value = _items.value!!.map {
                if (it.id == id) it.copy(state = result) else it
            }
        }
    }
}
