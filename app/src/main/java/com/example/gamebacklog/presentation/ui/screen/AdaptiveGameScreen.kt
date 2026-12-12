package com.example.gamebacklog.presentation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.gamebacklog.domain.model.GameItem

@Composable
fun AdaptiveGameScreen(
    windowSize: WindowWidthSizeClass,
    games: List<GameItem>,
    selectedId: Int?,
    onOpen: (Int) -> Unit,
    onToggle: (Int) -> Unit,
    onBack: () -> Unit
) {
    val selected = if (selectedId == null) games.firstOrNull() else games.find { it.id == selectedId }
    when (windowSize) {
        WindowWidthSizeClass.Compact -> {
            if (selectedId == null) {
                GameListScreen(games, onOpen, onToggle, Modifier.fillMaxSize())
            } else {
                GameDetailScreen(selected, onToggle, onBack, Modifier.fillMaxSize())
            }
        }
        WindowWidthSizeClass.Medium, WindowWidthSizeClass.Expanded -> {
            Row(Modifier.fillMaxSize()) {
                GameListScreen(games, onOpen, onToggle, Modifier.weight(1f).fillMaxHeight())
                GameDetailScreen(selected, onToggle, if (selectedId != null) onBack else null,
                    Modifier.weight(1f).fillMaxHeight())
            }
        }
        else -> {
            GameListScreen(games, onOpen, onToggle, Modifier.fillMaxSize())
        }
    }
}
