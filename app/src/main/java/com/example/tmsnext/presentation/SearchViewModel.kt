package com.example.tmsnext.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class SearchViewModel : ViewModel() {

    private val allItems = listOf(
        "Apple",
        "Banana",
        "Orange",
        "Pineapple",
        "Grapes",
        "Strawberry",
        "Watermelon"
    )

    private val queryFlow = MutableStateFlow("")

    val uiState: StateFlow<SearchUiState> =
        queryFlow
            .debounce(300)
            .distinctUntilChanged()
            .flatMapLatest { query ->
                flow {
                    if (query.isBlank()) {
                        emit(SearchUiState.Idle)
                        return@flow
                    }

                    emit(SearchUiState.Loading)
                    delay(1000)

                    if (query == "error") {
                        throw RuntimeException("Ошибка поиска")
                    }

                    val result = allItems.filter {
                        it.contains(query, ignoreCase = true)
                    }

                    if (result.isEmpty()) {
                        emit(SearchUiState.Empty)
                    } else {
                        emit(SearchUiState.Success(result))
                    }
                }.catch { e ->
                    emit(SearchUiState.Error(e.message ?: "Ошибка"))
                }
            }
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5_000),
                SearchUiState.Idle
            )

    fun onQueryChanged(text: String) {
        queryFlow.value = text
    }
}