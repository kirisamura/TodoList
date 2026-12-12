package com.example.gamebacklog.presentation.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gamebacklog.domain.model.GameItem
import com.example.gamebacklog.domain.usecase.GetGamesUseCase
import com.example.gamebacklog.domain.usecase.ToggleGameUseCase
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class GameUiState(
    val games: List<GameItem> = emptyList(),
    val isLoading: Boolean = true,
    val error: String? = null
)

class GameViewModel(
    private val getGames: GetGamesUseCase,
    private val toggleGame: ToggleGameUseCase,
    private val savedStateHandle: SavedStateHandle
) : ViewModel() {
    private val _uiState = MutableStateFlow(GameUiState())
    val uiState = _uiState.asStateFlow()
    val sessions = savedStateHandle.getStateFlow("sessions", 0)

    init { reload() }

    fun incrementSessions() {
        savedStateHandle["sessions"] = sessions.value + 1
    }

    fun reload() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            try {
                _uiState.value = GameUiState(games = getGames(), isLoading = false)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.update { it.copy(isLoading = false, error = "Не удалось загрузить список игр") }
            }
        }
    }

    fun toggle(id: Int) {
        viewModelScope.launch {
            try {
                toggleGame(id)
                val updated = getGames()
                _uiState.update { it.copy(games = updated, error = null) }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.update { it.copy(error = "Не удалось изменить статус игры") }
            }
        }
    }
}
