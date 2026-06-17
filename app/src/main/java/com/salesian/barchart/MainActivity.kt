package com.salesian.barchart

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val TAG = "MainActivityLog"

    companion object {
        private const val MAX_POINTS = 100
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etArt = findViewById<EditText>(R.id.etArt)
        val etBob = findViewById<EditText>(R.id.etBob)
        val etCal = findViewById<EditText>(R.id.etCal)
        val etDan = findViewById<EditText>(R.id.etDan)
        val etEli = findViewById<EditText>(R.id.etEli)

        val btnGenerate = findViewById<Button>(R.id.btnGenerate)
        val btnClear = findViewById<Button>(R.id.btnClear)
        val tvOutput = findViewById<TextView>(R.id.tvOutput)

        val players = listOf("Art", "Bob", "Cal", "Dan", "Eli")
        val editTexts = listOf(etArt, etBob, etCal, etDan, etEli)

        btnGenerate.setOnClickListener {
            Log.d(TAG, "Generate button clicked")

            try {
                val pointsList = parseAndValidateInputs(editTexts, players)
                    ?: return@setOnClickListener

                val chartText = buildBarChart(players, pointsList)
                tvOutput.text = chartText
                tvOutput.visibility = View.VISIBLE
                Log.d(TAG, "Chart generated successfully")
            } catch (e: Exception) {
                Log.e(TAG, "Unexpected error generating chart", e)
                Toast.makeText(
                    this,
                    "An unexpected error occurred: ${e.localizedMessage ?: "Unknown error"}",
                    Toast.LENGTH_LONG
                ).show()
            }
        }

        btnClear.setOnClickListener {
            Log.d(TAG, "Clear button clicked")

            for (et in editTexts) {
                et.text.clear()
            }

            tvOutput.text = ""
            tvOutput.visibility = View.GONE
            Log.d(TAG, "All fields and output cleared")
        }
    }

    /**
     * Parses and validates all player input fields.
     * Returns the list of validated points, or null if validation failed
     * (a Toast is shown to the user in that case).
     */
    private fun parseAndValidateInputs(
        editTexts: List<EditText>,
        players: List<String>
    ): List<Int>? {
        val pointsList = mutableListOf<Int>()

        for (i in editTexts.indices) {
            val et = editTexts[i]
            val playerName = players[i]
            val inputStr = et.text.toString().trim()

            if (inputStr.isEmpty()) {
                val message = "Please enter points for $playerName"
                Log.w(TAG, "Validation error: Empty field for player $playerName")
                Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
                et.requestFocus()
                return null
            }

            val points: Int
            try {
                points = inputStr.toInt()
            } catch (e: NumberFormatException) {
                val message = "Invalid number for $playerName: '$inputStr'"
                Log.w(TAG, "Validation error: $message", e)
                Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
                et.requestFocus()
                return null
            }

            if (points < 0) {
                val message = "Points for $playerName cannot be negative"
                Log.w(TAG, "Validation error: Negative points for $playerName ($points)")
                Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
                et.requestFocus()
                return null
            }

            if (points > MAX_POINTS) {
                val message = "Points for $playerName cannot exceed $MAX_POINTS"
                Log.w(TAG, "Validation error: Points for $playerName ($points) exceed max ($MAX_POINTS)")
                Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
                et.requestFocus()
                return null
            }

            Log.d(TAG, "Player: $playerName, Points entered: $points")
            pointsList.add(points)
        }

        return pointsList
    }

    /**
     * Builds the text-based bar chart from validated player data.
     */
    private fun buildBarChart(players: List<String>, pointsList: List<Int>): String {
        val chartBuilder = StringBuilder()
        chartBuilder.append("Points for Game\n\n")

        for (i in players.indices) {
            val playerName = players[i]
            val points = pointsList[i]
            val paddedName = playerName.padEnd(5, ' ')
            val asteriskString = "*".repeat(points)

            Log.d(TAG, "Player: $playerName, Asterisk String: $asteriskString")
            chartBuilder.append(paddedName).append(asteriskString).append("\n")
        }

        return chartBuilder.toString().trimEnd()
    }
}
