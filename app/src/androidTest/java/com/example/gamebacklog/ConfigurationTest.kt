package com.example.gamebacklog

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ConfigurationTest {
    @get:Rule val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun sessionCounter_survivesActivityRecreation() {
        composeRule.onNodeWithTag("increment_sessions").performClick()
        composeRule.onNodeWithTag("session_count").assertTextEquals("Сессии: 1")
        composeRule.activityRule.scenario.recreate()
        composeRule.onNodeWithTag("session_count").assertTextEquals("Сессии: 1")
    }
}
