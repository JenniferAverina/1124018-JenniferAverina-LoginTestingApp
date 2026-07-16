package com.example.logintestingapp.ui.login

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.logintestingapp.ui.theme.LoginTestingAppTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

@RunWith(AndroidJUnit4::class)
class LoginScreenTest {
    @get:Rule
    val composeTestRule = createComposeRule()
    @Test
    fun loginScreen_shouldDisplayAllComponents() {
        composeTestRule.setContent {
            LoginTestingAppTheme {
                LoginScreen(
                    uiState = LoginUiState(),
                    onUsernameChange = {},
                    onPasswordChange = {},
                    onLoginClick = {}
                )
            }
        }
        composeTestRule.onNodeWithText("Login Screen").assertExists()
        composeTestRule.onNodeWithTag("usernameField").assertExists()
        composeTestRule.onNodeWithTag("passwordField").assertExists()
        composeTestRule.onNodeWithTag("loginButton").assertExists()
    }
    @Test
    fun loginScreen_whenSuccess_shouldDisplaySuccessMessage() {
        composeTestRule.setContent {
            LoginTestingAppTheme {
                LoginScreen(
                    uiState = LoginUiState(
                        username = "admin",
                        password = "123456",
                        isLoginSuccess = true
                    ),
                    onUsernameChange = {},
                    onPasswordChange = {},
                    onLoginClick = {}
                )
            }
        }
        composeTestRule.onNodeWithTag("successMessage").assertExists()
        composeTestRule.onNodeWithText("Login berhasil").assertExists()
    }

    @Test
    fun loginScreen_whenError_shouldDisplayErrorMessage() {
        composeTestRule.setContent {
            LoginTestingAppTheme {
                LoginScreen(
                    uiState = LoginUiState(
                        errorMessage = "Username atau password salah"
                    ),
                    onUsernameChange = {},
                    onPasswordChange = {},
                    onLoginClick = {}
                )
            }
        }
        composeTestRule.onNodeWithTag("errorMessage").assertExists()
        composeTestRule.onNodeWithText("Username atau password salah").assertExists()
    }

    @Test
    fun usernameField_shouldAcceptInput() {
        composeTestRule.setContent {
            var uiState by remember { mutableStateOf(LoginUiState()) }
            LoginTestingAppTheme {
                LoginScreen(
                    uiState = uiState,
                    onUsernameChange = {
                        uiState = uiState.copy(
                            username =
                                it
                        )
                    },
                    onPasswordChange = {
                        uiState = uiState.copy(
                            password =
                                it
                        )
                    },
                    onLoginClick = {}
                )
            }
        }
        composeTestRule.onNodeWithTag("usernameField").performTextInput("admin")
        composeTestRule.onNodeWithText("admin").assertExists()
    }
    @Test
    fun loginButton_shouldBeClickable() {
        var isClicked = false
        composeTestRule.setContent {
            LoginTestingAppTheme {
                LoginScreen(
                    uiState = LoginUiState(),
                    onUsernameChange = {},
                    onPasswordChange = {},
                    onLoginClick = { isClicked = true }
                )
            }
        }

        composeTestRule.onNodeWithTag("loginButton").performClick()
        assert(isClicked)
    }
}