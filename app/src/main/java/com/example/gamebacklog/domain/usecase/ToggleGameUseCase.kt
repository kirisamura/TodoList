package com.example.gamebacklog.domain.usecase

import com.example.gamebacklog.domain.repository.GameRepository

class ToggleGameUseCase(private val repository: GameRepository) {
    suspend operator fun invoke(id: Int) = repository.toggleGame(id)
}
