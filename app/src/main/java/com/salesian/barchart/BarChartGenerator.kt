package com.salesian.barchart

/**
 * Pure-Kotlin logic for input validation and bar-chart rendering.
 * Extracted from MainActivity so it can be unit-tested without Android dependencies.
 */
object BarChartGenerator {

    data class ValidationResult(
        val isValid: Boolean,
        val points: List<Int> = emptyList(),
        val errorMessage: String? = null
    )

    /**
     * Validates a list of raw input strings.
     * Returns a [ValidationResult] with parsed points on success,
     * or an error message on failure.
     */
    fun validateInputs(inputs: List<String>): ValidationResult {
        val points = mutableListOf<Int>()
        for (input in inputs) {
            val trimmed = input.trim()
            if (trimmed.isEmpty()) {
                return ValidationResult(false, errorMessage = "Please enter points for all players")
            }
            val value = trimmed.toIntOrNull()
                ?: return ValidationResult(false, errorMessage = "Please enter valid numbers")
            if (value < 0) {
                return ValidationResult(false, errorMessage = "Points cannot be negative")
            }
            points.add(value)
        }
        return ValidationResult(true, points = points)
    }

    /**
     * Builds a text-based bar chart from player names and their points.
     *
     * @param players list of player names
     * @param points  list of point values (same size as [players])
     * @param namePadLength column width used to align the asterisk bars
     * @return the formatted bar-chart string (no trailing newline)
     */
    fun buildChart(
        players: List<String>,
        points: List<Int>,
        namePadLength: Int = 5
    ): String {
        require(players.size == points.size) {
            "players and points must have the same size"
        }
        val sb = StringBuilder()
        sb.append("Points for Game\n\n")
        for (i in players.indices) {
            val paddedName = players[i].padEnd(namePadLength, ' ')
            val asterisks = "*".repeat(points[i])
            sb.append(paddedName).append(asterisks).append("\n")
        }
        return sb.toString().trimEnd()
    }
}
