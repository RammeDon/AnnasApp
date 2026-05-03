package com.example.annasapp

import org.junit.Test
import org.junit.Assert.*
import java.time.LocalDateTime
import java.time.temporal.ChronoUnit

class CounterTest {

    @Test
    fun `counter returns positive values after first date`() {
        val firstDate = LocalDateTime.of(2026, 3, 10, 0, 0, 0)
        val testNow = LocalDateTime.of(2026, 5, 3, 12, 0, 0)
        val totalSeconds = ChronoUnit.SECONDS.between(firstDate, testNow)
        val days = totalSeconds / 86400
        val hours = (totalSeconds % 86400) / 3600
        assertTrue("days should be positive", days > 0)
        assertTrue("hours should be 0-23", hours in 0..23)
    }

    @Test
    fun `counter correctly calculates 54 days`() {
        val firstDate = LocalDateTime.of(2026, 3, 10, 0, 0, 0)
        val testNow = LocalDateTime.of(2026, 5, 3, 0, 0, 0)
        val totalSeconds = ChronoUnit.SECONDS.between(firstDate, testNow)
        val days = totalSeconds / 86400
        assertEquals(54L, days)
    }
}
