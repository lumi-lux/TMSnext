package com.example.tmsnext.presentation

sealed class SearchUiState {
    object Idle : SearchUiState()
    object Loading : SearchUiState()
    object Empty : SearchUiState()
    data class Success(val data: List<String>) : SearchUiState()
    data class Error(val message: String) : SearchUiState()
}
