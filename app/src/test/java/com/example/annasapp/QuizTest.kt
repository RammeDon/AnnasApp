package com.example.annasapp

import org.junit.Test
import org.junit.Assert.*

class QuizTest {

    private val questions = listOf(
        Triple("Don't be so shy, ____",
               listOf("Come on over", "Take off your clothes", "It's just a phase", "We're running late"),
               1),
        Triple("Who did I look like on our first date?",
               listOf("A lost tourist", "Zelensky", "A philosophy professor", "Edward Cullen"),
               1)
    )

    @Test
    fun `correct answers are at index 1 for both questions`() {
        questions.forEach { (_, options, correctIndex) ->
            assertEquals(1, correctIndex)
            assertTrue(options.size == 4)
        }
    }

    @Test
    fun `correct answer for Q1 is Sabrina Carpenter lyric`() {
        val (_, options, correctIndex) = questions[0]
        assertEquals("Take off your clothes", options[correctIndex])
    }

    @Test
    fun `correct answer for Q2 is Zelensky`() {
        val (_, options, correctIndex) = questions[1]
        assertEquals("Zelensky", options[correctIndex])
    }
}
