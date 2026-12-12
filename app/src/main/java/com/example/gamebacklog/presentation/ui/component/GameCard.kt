package com.example.gamebacklog.presentation.ui.component

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.example.gamebacklog.R
import com.example.gamebacklog.domain.model.GameItem

data class GameCardModel(
    val title: String,
    val description: String,
    @DrawableRes val imageResource: Int
)

fun GameItem.toCardModel() = GameCardModel(title, description, when (imageKey) {
    "minecraft" -> R.drawable.game_minecraft
    "hollow_knight" -> R.drawable.game_hollow_knight
    "slay_the_spire" -> R.drawable.game_slay_the_spire
    else -> R.drawable.ic_gamepad
})

@Composable
fun GameCard(game: GameItem, onOpen: () -> Unit, onToggle: () -> Unit) {
    val card = game.toCardModel()
    Card(modifier = Modifier.fillMaxWidth().testTag("game_${game.id}")) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(
                    painter = painterResource(card.imageResource),
                    contentDescription = card.title,
                    modifier = Modifier.size(width = 112.dp, height = 56.dp),
                    contentScale = ContentScale.Fit
                )
                Spacer(Modifier.width(16.dp))
                Column(Modifier.weight(1f)) {
                    Text(card.title, style = MaterialTheme.typography.titleLarge)
                    Text(game.genre, style = MaterialTheme.typography.labelLarge)
                }
            }
            Spacer(Modifier.height(12.dp))
            Text(card.description, style = MaterialTheme.typography.bodyMedium)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = game.isCompleted,
                    onCheckedChange = { onToggle() },
                    modifier = Modifier.testTag("toggle_${game.id}").semantics {
                        contentDescription = "Отметка прохождения: ${game.title}"
                    }
                )
                Text(if (game.isCompleted) "Пройдено" else "В планах",
                    modifier = Modifier.weight(1f).testTag("status_${game.id}"))
            }
            TextButton(onClick = onOpen, modifier = Modifier.testTag("open_${game.id}")) {
                Text("Подробнее")
            }
        }
    }
}
