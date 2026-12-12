package com.example.gamebacklog.data.model

import com.example.gamebacklog.domain.model.GameItem

data class GameItemDto(
    val id: Int,
    val title: String,
    val description: String,
    val genre: String,
    val imageKey: String,
    val isCompleted: Boolean
) {
    fun toDomain() = GameItem(id, title, description, genre, imageKey, isCompleted)
}
