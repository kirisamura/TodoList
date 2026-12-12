package com.example.gamebacklog.presentation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.gamebacklog.domain.model.GameItem
import com.example.gamebacklog.presentation.ui.component.GameCard

@Composable
fun GameListScreen(games: List<GameItem>, onOpen: (Int) -> Unit, onToggle: (Int) -> Unit,
                   modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier.testTag("game_list"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(games, key = { it.id }) { game ->
            GameCard(game, onOpen = { onOpen(game.id) }, onToggle = { onToggle(game.id) })
        }
    }
}
