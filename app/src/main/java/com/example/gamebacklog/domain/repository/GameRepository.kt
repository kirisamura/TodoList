package com.example.gamebacklog.domain.repository

import com.example.gamebacklog.domain.model.GameItem

interface GameRepository {
    suspend fun getGames(): List<GameItem>
    suspend fun toggleGame(id: Int)
}
