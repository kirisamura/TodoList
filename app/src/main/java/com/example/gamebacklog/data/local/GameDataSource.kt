package com.example.gamebacklog.data.local

import com.example.gamebacklog.data.model.GameItemDto

fun interface GameDataSource {
    fun readGames(): List<GameItemDto>
}
