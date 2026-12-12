package com.example.gamebacklog.data.local

import android.content.Context
import com.example.gamebacklog.data.model.GameItemDto
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class GameJsonDataSource(context: Context) : GameDataSource {
    private val appContext = context.applicationContext

    override fun readGames(): List<GameItemDto> {
        val json = appContext.assets.open("games.json").bufferedReader().use { it.readText() }
        val type = object : TypeToken<List<GameItemDto>>() {}.type
        val result: List<GameItemDto> = requireNotNull(Gson().fromJson(json, type))
        require(result.map { it.id }.distinct().size == result.size) {
            "Идентификаторы игр должны быть уникальными"
        }
        return result
    }
}
