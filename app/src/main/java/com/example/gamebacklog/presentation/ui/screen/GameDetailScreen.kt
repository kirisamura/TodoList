package com.example.gamebacklog.presentation.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.gamebacklog.domain.model.GameItem
import com.example.gamebacklog.presentation.ui.component.toCardModel

@Composable
fun GameDetailScreen(game: GameItem?, onToggle: (Int) -> Unit, onBack: (() -> Unit)?,
                     modifier: Modifier = Modifier) {
    Column(modifier.testTag("detail_screen").verticalScroll(rememberScrollState()).padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)) {
        if (game == null) {
            Text("Игра не найдена")
        } else {
            Image(
                painter = painterResource(game.toCardModel().imageResource),
                contentDescription = game.title,
                modifier = Modifier.widthIn(max = 460.dp).fillMaxWidth().aspectRatio(460f / 215f),
                contentScale = ContentScale.Fit
            )
            Text(game.title, style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.testTag("detail_title"))
            Text(game.genre, style = MaterialTheme.typography.titleMedium)
            Text(game.description, style = MaterialTheme.typography.bodyLarge)
            Text("Статус: ${if (game.isCompleted) "Пройдено" else "В планах"}",
                modifier = Modifier.testTag("detail_status"))
            Button(onClick = { onToggle(game.id) }) {
                Text(if (game.isCompleted) "Вернуть в планы" else "Отметить пройденной")
            }
        }
        if (onBack != null) {
            OutlinedButton(onClick = onBack, modifier = Modifier.testTag("back_to_list")) { Text("Назад") }
        }
    }
}
