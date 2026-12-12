package com.example.gamebacklog.domain.model

data class GameItem(
    val id: Int,
    val title: String,
    val description: String,
    val genre: String,
    val imageKey: String,
    val isCompleted: Boolean
)
