package com.example.todoproject

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import org.junit.Rule
import org.junit.Test
import java.util.UUID

class AuthNavigationTest {

    // This rule launches the MainActivity before each test
    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    // This rule registers the IdlingResource before each test and unregisters it after
    @get:Rule
    val idlingResourceRule = IdlingResourceRule(EspressoIdlingResource.countingIdlingResource)

    @Test
    fun signUp_navigatesToTodoListScreen_onSuccess() {
        // Use a unique username for each test run to avoid conflicts
        val username = "user_${UUID.randomUUID()}"
        val password = "password123"

        // 1. Start on the Login screen and click the button to navigate to Sign Up
        composeTestRule.onNodeWithTag("signup_nav_button").performClick()

        // 2. On the Sign Up screen, find the fields and type in the new credentials
        composeTestRule.onNodeWithTag("signup_username_field").performTextInput(username)
        composeTestRule.onNodeWithTag("signup_password_field").performTextInput(password)

        // 3. Click the main "Sign Up" button. This will start a background task.
        // Espresso will now wait for the idling resource to become idle before proceeding.
        composeTestRule.onNodeWithTag("signup_button").performClick()

        // 4. Assert that we have navigated to the Todo List screen. This code will only
        //    run after the background task is complete.
        composeTestRule.onNodeWithTag("todo_list_screen").assertIsDisplayed()
    }
}