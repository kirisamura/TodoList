package com.example.gamebacklog

import com.example.gamebacklog.data.local.GameDataSource
import com.example.gamebacklog.data.model.GameItemDto
import com.example.gamebacklog.data.repository.GameRepositoryImpl
import com.example.gamebacklog.domain.usecase.GetGamesUseCase
import com.example.gamebacklog.domain.usecase.ToggleGameUseCase
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Test
import java.io.File

class GameUseCasesTest {
    private fun repository(): GameRepositoryImpl {
        val source = GameDataSource {
            val json = File("src/main/assets/games.json").readText()
            val type = object : TypeToken<List<GameItemDto>>() {}.type
            Gson().fromJson<List<GameItemDto>>(json, type)
        }
        return GameRepositoryImpl(source)
    }

    @Test
    fun getGamesUseCase_returnsThreeGamesFromJson() = runBlocking {
        val games = GetGamesUseCase(repository())()
        assertEquals(3, games.size)
        assertEquals(listOf("Minecraft", "Hollow Knight", "Slay the Spire"), games.map { it.title })
    }

    @Test
    fun toggleGame_changesOnlySelectedStatus() = runBlocking {
        val repo = repository()
        val get = GetGamesUseCase(repo)
        val before = get()
        ToggleGameUseCase(repo)(1)
        val after = get()
        assertFalse(before.first().isCompleted)
        assertTrue(after.first().isCompleted)
        assertEquals(before.drop(1), after.drop(1))
        assertEquals(before.first().copy(isCompleted = true), after.first())
    }

    @Test
    fun toggleTwice_restoresInitialState() = runBlocking {
        val repo = repository()
        val before = repo.getGames()
        repo.toggleGame(3)
        repo.toggleGame(3)
        assertEquals(before, repo.getGames())
    }

    @Test
    fun newRepository_startsWithOriginalJson() = runBlocking {
        val repo = repository()
        repo.toggleGame(1)
        assertFalse(repository().getGames().first().isCompleted)
    }
}
