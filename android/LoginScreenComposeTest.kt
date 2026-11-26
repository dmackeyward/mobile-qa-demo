package com.example.payflow

// Jetpack Compose UI test example — PayFlow (sample).
// Demonstrates: test tags, performTextInput/performClick, assertIsDisplayed.

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import org.junit.Rule
import org.junit.Test

class LoginScreenComposeTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun loginScreen_displaysErrorOnInvalidCredentials() {
        composeTestRule.setContent { LoginScreen() }

        composeTestRule.onNodeWithTag("email_field")
            .performTextInput("test.user@example.com")
        composeTestRule.onNodeWithTag("password_field")
            .performTextInput("wrong-password")
        composeTestRule.onNodeWithTag("login_button")
            .performClick()

        composeTestRule.onNodeWithText("Invalid email or password")
            .assertIsDisplayed()
    }

    @Test
    fun loginScreen_navigatesToDashboardOnValidCredentials() {
        composeTestRule.setContent { LoginScreen() }

        composeTestRule.onNodeWithTag("email_field")
            .performTextInput("test.user@example.com")
        composeTestRule.onNodeWithTag("password_field")
            .performTextInput("correct-horse-battery-staple")
        composeTestRule.onNodeWithTag("login_button")
            .performClick()

        composeTestRule.onNodeWithTag("dashboard_screen")
            .assertIsDisplayed()
    }
}
