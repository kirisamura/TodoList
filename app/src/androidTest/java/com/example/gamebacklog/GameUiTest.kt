package com.example.gamebacklog

import androidx.activity.ComponentActivity
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.lifecycle.SavedStateHandle
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.gamebacklog.data.local.GameJsonDataSource
import com.example.gamebacklog.data.repository.GameRepositoryImpl
import com.example.gamebacklog.domain.usecase.GetGamesUseCase
import com.example.gamebacklog.domain.usecase.ToggleGameUseCase
import com.example.gamebacklog.navigation.GameApp
import com.example.gamebacklog.presentation.ui.theme.GameBacklogTheme
import com.example.gamebacklog.presentation.viewmodel.GameViewModel
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class GameUiTest {
    @get:Rule val composeRule = createAndroidComposeRule<ComponentActivity>()

    @Before
    fun setup() {
        val repo = GameRepositoryImpl(GameJsonDataSource(composeRule.activity))
        lateinit var vm: GameViewModel
        composeRule.runOnUiThread {
            vm = GameViewModel(GetGamesUseCase(repo), ToggleGameUseCase(repo), SavedStateHandle())
        }
        composeRule.setContent {
            GameBacklogTheme {
                // Фиксированный размер макета делает сценарии независимыми от устройства.
                GameApp(vm, WindowWidthSizeClass.Compact)
            }
        }
        composeRule.waitUntil(timeoutMillis = 10_000) {
            composeRule.onAllNodesWithTag("game_list").fetchSemanticsNodes().isNotEmpty()
        }
    }

    @Test
    fun list_displaysAllThreeGamesFromJson() {
        listOf(1 to "Minecraft", 2 to "Hollow Knight", 3 to "Slay the Spire").forEach { (id, title) ->
            composeRule.onNodeWithTag("game_list").performScrollToNode(hasTestTag("game_$id"))
            composeRule.onNodeWithText(title).assertIsDisplayed()
        }
    }

    @Test
    fun checkbox_switchesCompletionStatus() {
        composeRule.onNodeWithTag("game_list").performScrollToNode(hasTestTag("toggle_1"))
        composeRule.onNodeWithTag("toggle_1").assertIsOff().performClick()
        composeRule.waitUntil(5_000) {
            composeRule.onAllNodes(hasTestTag("toggle_1") and isOn()).fetchSemanticsNodes().size == 1
        }
        composeRule.onNodeWithTag("status_1").assertTextEquals("Пройдено")
        composeRule.onNodeWithTag("toggle_1").performClick()
        composeRule.waitUntil(5_000) {
            composeRule.onAllNodes(hasTestTag("toggle_1") and isOff()).fetchSemanticsNodes().size == 1
        }
        composeRule.onNodeWithTag("status_1").assertTextEquals("В планах")
    }

    @Test
    fun navigation_listToDetailsAndBack() {
        composeRule.onNodeWithTag("game_list").performScrollToNode(hasTestTag("open_1"))
        composeRule.onNodeWithTag("open_1").performClick()
        composeRule.onNodeWithTag("detail_title").assertTextEquals("Minecraft")
        composeRule.onNodeWithTag("back_to_list").performScrollTo().performClick()
        composeRule.onNodeWithTag("game_list").assertExists()
        composeRule.onNodeWithTag("detail_screen").assertDoesNotExist()
    }
}
