package com.example.gamebacklog.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.gamebacklog.presentation.ui.screen.AdaptiveGameScreen
import com.example.gamebacklog.presentation.viewmodel.GameViewModel

@Composable
fun GameApp(viewModel: GameViewModel, windowSize: WindowWidthSizeClass,
            navController: NavHostController = rememberNavController()) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val sessions by viewModel.sessions.collectAsStateWithLifecycle()
    Surface(Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxSize().safeDrawingPadding()) {
            Text("Игры на прохождение", style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 16.dp))
            Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically) {
                Text("Сессии: $sessions", Modifier.weight(1f).testTag("session_count"))
                TextButton(onClick = viewModel::incrementSessions,
                    modifier = Modifier.testTag("increment_sessions")) { Text("+ Сессия") }
            }
            Text("Пройдено: ${state.games.count { it.isCompleted }} из ${state.games.size}",
                Modifier.padding(horizontal = 16.dp), style = MaterialTheme.typography.labelLarge)
            if (state.error != null) {
                Text(state.error!!, Modifier.padding(16.dp), color = MaterialTheme.colorScheme.error)
                TextButton(onClick = viewModel::reload) { Text("Повторить загрузку") }
            }
            when {
                state.isLoading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
                state.games.isEmpty() -> Text("Список игр пуст", Modifier.padding(16.dp))
                else -> NavHost(navController, startDestination = "Home", modifier = Modifier.weight(1f)) {
                    composable("Home") {
                        AdaptiveGameScreen(windowSize, state.games, null,
                            onOpen = { navController.navigate("Details/$it") { launchSingleTop = true } },
                            onToggle = viewModel::toggle, onBack = { navController.popBackStack() })
                    }
                    composable("Details/{gameId}", arguments = listOf(navArgument("gameId") {
                        type = NavType.IntType
                    })) { entry ->
                        AdaptiveGameScreen(windowSize, state.games, entry.arguments?.getInt("gameId"),
                            onOpen = { id ->
                                navController.navigate("Details/$id") {
                                    popUpTo("Home")
                                    launchSingleTop = true
                                }
                            }, onToggle = viewModel::toggle, onBack = { navController.popBackStack() })
                    }
                }
            }
        }
    }
}
