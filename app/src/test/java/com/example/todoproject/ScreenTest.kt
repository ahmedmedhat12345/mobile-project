package com.example.todoproject

import org.junit.Assert.assertEquals
import org.junit.Test

class ScreenTest {

    @Test
    fun `TodoList screen holds correct userId`() {
        // Arrange: Create a user ID
        val expectedUserId = 123

        // Act: Create an instance of the TodoList screen
        val todoListScreen = Screen.TodoList(expectedUserId)

        // Assert: Check that the userId in the object is the one we provided
        assertEquals(expectedUserId, todoListScreen.userId)
    }
}