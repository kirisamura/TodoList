package com.example.gamebacklog.domain.usecase

import com.example.gamebacklog.domain.repository.GameRepository

class GetGamesUseCase(private val repository: GameRepository) {
    suspend operator fun invoke() = repository.getGames()
}
