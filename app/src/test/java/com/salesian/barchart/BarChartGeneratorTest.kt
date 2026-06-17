package com.salesian.barchart

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class BarChartGeneratorTest {

    // ── validateInputs ──────────────────────────────────────────────────

    @Test
    fun `valid inputs are parsed correctly`() {
        val result = BarChartGenerator.validateInputs(listOf("3", "5", "0", "10", "7"))
        assertTrue(result.isValid)
        assertEquals(listOf(3, 5, 0, 10, 7), result.points)
        assertNull(result.errorMessage)
    }

    @Test
    fun `empty string is rejected`() {
        val result = BarChartGenerator.validateInputs(listOf("3", "", "2"))
        assertFalse(result.isValid)
        assertEquals("Please enter points for all players", result.errorMessage)
    }

    @Test
    fun `whitespace-only string is rejected`() {
        val result = BarChartGenerator.validateInputs(listOf("  ", "4"))
        assertFalse(result.isValid)
        assertEquals("Please enter points for all players", result.errorMessage)
    }

    @Test
    fun `negative number is rejected`() {
        val result = BarChartGenerator.validateInputs(listOf("5", "-1"))
        assertFalse(result.isValid)
        assertEquals("Points cannot be negative", result.errorMessage)
    }

    @Test
    fun `non-numeric input is rejected`() {
        val result = BarChartGenerator.validateInputs(listOf("abc"))
        assertFalse(result.isValid)
        assertEquals("Please enter valid numbers", result.errorMessage)
    }

    @Test
    fun `decimal input is rejected`() {
        val result = BarChartGenerator.validateInputs(listOf("3.5"))
        assertFalse(result.isValid)
        assertEquals("Please enter valid numbers", result.errorMessage)
    }

    @Test
    fun `input with leading and trailing spaces is accepted`() {
        val result = BarChartGenerator.validateInputs(listOf(" 4 ", " 6 "))
        assertTrue(result.isValid)
        assertEquals(listOf(4, 6), result.points)
    }

    @Test
    fun `empty list of inputs is valid`() {
        val result = BarChartGenerator.validateInputs(emptyList())
        assertTrue(result.isValid)
        assertEquals(emptyList<Int>(), result.points)
    }

    @Test
    fun `single valid input`() {
        val result = BarChartGenerator.validateInputs(listOf("42"))
        assertTrue(result.isValid)
        assertEquals(listOf(42), result.points)
    }

    @Test
    fun `zero is accepted`() {
        val result = BarChartGenerator.validateInputs(listOf("0"))
        assertTrue(result.isValid)
        assertEquals(listOf(0), result.points)
    }

    @Test
    fun `first failing input stops early`() {
        val result = BarChartGenerator.validateInputs(listOf("5", "abc", "-1"))
        assertFalse(result.isValid)
        assertEquals("Please enter valid numbers", result.errorMessage)
    }

    // ── buildChart ──────────────────────────────────────────────────────

    @Test
    fun `chart renders correctly for typical input`() {
        val players = listOf("Art", "Bob", "Cal", "Dan", "Eli")
        val points = listOf(3, 5, 0, 10, 7)

        val expected = """
            Points for Game

            Art  ***
            Bob  *****
            Cal  
            Dan  **********
            Eli  *******
        """.trimIndent()

        assertEquals(expected, BarChartGenerator.buildChart(players, points))
    }

    @Test
    fun `chart with all zeros produces no asterisks`() {
        val chart = BarChartGenerator.buildChart(listOf("A"), listOf(0), namePadLength = 3)
        // trimEnd() strips trailing whitespace, so padded name with zero asterisks gets trimmed
        val expected = "Points for Game\n\nA"
        assertEquals(expected, chart)
    }

    @Test
    fun `custom name pad length is honoured`() {
        val chart = BarChartGenerator.buildChart(
            listOf("LongName"),
            listOf(2),
            namePadLength = 10
        )
        assertTrue(chart.contains("LongName  **"))
    }

    @Test
    fun `chart with single player`() {
        val chart = BarChartGenerator.buildChart(listOf("Art"), listOf(4))
        val expected = "Points for Game\n\nArt  ****"
        assertEquals(expected, chart)
    }

    @Test(expected = IllegalArgumentException::class)
    fun `mismatched sizes throws`() {
        BarChartGenerator.buildChart(listOf("Art", "Bob"), listOf(1))
    }

    @Test
    fun `chart with empty player list`() {
        val chart = BarChartGenerator.buildChart(emptyList(), emptyList())
        assertEquals("Points for Game", chart)
    }

    @Test
    fun `name shorter than pad length is right-padded`() {
        val chart = BarChartGenerator.buildChart(listOf("AB"), listOf(3), namePadLength = 5)
        assertTrue(chart.contains("AB   ***"))
    }

    @Test
    fun `name equal to pad length has no extra spaces`() {
        val chart = BarChartGenerator.buildChart(listOf("ABCDE"), listOf(2), namePadLength = 5)
        assertTrue(chart.contains("ABCDE**"))
    }

    @Test
    fun `large point value renders many asterisks`() {
        val chart = BarChartGenerator.buildChart(listOf("X"), listOf(100), namePadLength = 3)
        val asterisks = "*".repeat(100)
        assertTrue(chart.contains("X  $asterisks"))
    }
}
