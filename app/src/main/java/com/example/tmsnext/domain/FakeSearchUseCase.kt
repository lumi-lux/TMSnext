package com.example.tmsnext.domain

import kotlinx.coroutines.delay

class FakeSearchUseCase {

    private val data = listOf(
        "Apple", "Banana", "Orange", "Avocado",
        "Mango", "Melon", "Grapes", "Pineapple"
    )

    suspend fun search(query: String): List<String> {
        delay(1000)

        if (query == "error") {
            throw RuntimeException("Ошибка поиска")
        }

        return data.filter {
            it.contains(query, ignoreCase = true)
        }
    }
}
