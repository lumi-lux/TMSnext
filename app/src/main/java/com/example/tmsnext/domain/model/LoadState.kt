package com.example.tmsnext.domain.model

sealed class LoadState {
    object Loading : LoadState()
    data class Success(val data: String) : LoadState()
    data class Error(val message: String) : LoadState()
}
