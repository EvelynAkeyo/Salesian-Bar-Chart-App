package com.salesian.barchart

import android.widget.EditText

/**
 * Shared utility for parsing and validating player score inputs.
 */
object InputValidator {

    sealed class ValidationResult {
        data class Success(val points: List<Int>) : ValidationResult()
        data class EmptyField(val playerName: String) : ValidationResult()
        data class NegativeValue(val playerName: String, val value: Int) : ValidationResult()
        data class InvalidFormat(val playerName: String) : ValidationResult()
    }

    fun parsePoints(
        editTexts: List<EditText>,
        players: List<String>
    ): ValidationResult {
        val points = mutableListOf<Int>()

        for (i in editTexts.indices) {
            val inputStr = editTexts[i].text.toString().trim()
            val playerName = players[i]

            if (inputStr.isEmpty()) {
                return ValidationResult.EmptyField(playerName)
            }

            val value = inputStr.toIntOrNull()
                ?: return ValidationResult.InvalidFormat(playerName)

            if (value < 0) {
                return ValidationResult.NegativeValue(playerName, value)
            }

            points.add(value)
        }

        return ValidationResult.Success(points)
    }
}
