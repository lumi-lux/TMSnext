package com.example.tmsnext.domain.usecase

import kotlinx.coroutines.delay
import kotlin.random.Random

class FakeLoadUseCase {

    suspend fun execute(): String {
        delay(2000)

        if (Random.nextBoolean()) {
            throw Exception("Ошибка загрузки")
        }

        return "Данные загружены"
    }
}
