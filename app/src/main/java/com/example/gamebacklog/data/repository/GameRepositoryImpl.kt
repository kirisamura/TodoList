package com.example.gamebacklog.data.repository

import com.example.gamebacklog.data.local.GameDataSource
import com.example.gamebacklog.domain.model.GameItem
import com.example.gamebacklog.domain.repository.GameRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext

class GameRepositoryImpl(
    private val source: GameDataSource,
    private val ioDispatcher: CoroutineDispatcher = Dispatchers.IO
) : GameRepository {
    private val mutex = Mutex()
    private var cache: List<GameItem>? = null

    private fun loadLocked(): List<GameItem> =
        cache ?: source.readGames().map { it.toDomain() }.also { cache = it }

    override suspend fun getGames(): List<GameItem> = withContext(ioDispatcher) {
        mutex.withLock { loadLocked().toList() }
    }

    override suspend fun toggleGame(id: Int) = withContext(ioDispatcher) {
        mutex.withLock {
            val current = loadLocked()
            require(current.any { it.id == id }) { "Игра с id=$id не найдена" }
            cache = current.map {
                if (it.id == id) it.copy(isCompleted = !it.isCompleted) else it
            }
        }
    }
}
