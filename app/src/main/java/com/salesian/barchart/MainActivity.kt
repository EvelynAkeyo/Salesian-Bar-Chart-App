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

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editTexts = listOf(
            findViewById<EditText>(R.id.etArt),
            findViewById<EditText>(R.id.etBob),
            findViewById<EditText>(R.id.etCal),
            findViewById<EditText>(R.id.etDan),
            findViewById<EditText>(R.id.etEli)
        )

        val btnGenerate = findViewById<Button>(R.id.btnGenerate)
        val btnClear = findViewById<Button>(R.id.btnClear)
        val tvOutput = findViewById<TextView>(R.id.tvOutput)

        val players = listOf("Art", "Bob", "Cal", "Dan", "Eli")

        btnGenerate.setOnClickListener {
            Log.d(TAG, "Generate button clicked")

            when (val result = InputValidator.parsePoints(editTexts, players)) {
                is InputValidator.ValidationResult.EmptyField -> {
                    showError("Please enter points for all players",
                        "Input error: Empty field for player ${result.playerName}")
                }
                is InputValidator.ValidationResult.NegativeValue -> {
                    showError("Points cannot be negative",
                        "Input error: Negative points entered for player ${result.playerName} (${result.value})")
                }
                is InputValidator.ValidationResult.InvalidFormat -> {
                    showError("Please enter valid numbers",
                        "Input error: Invalid number format for player ${result.playerName}")
                }
                is InputValidator.ValidationResult.Success -> {
                    result.points.forEachIndexed { i, pts ->
                        Log.d(TAG, "Player: ${players[i]}, Points entered: $pts")
                    }

                    val chart = BarChartGenerator.generate(players, result.points)
                    Log.d(TAG, "Chart generated successfully")

                    tvOutput.text = chart
                    tvOutput.visibility = View.VISIBLE
                }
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

    private fun showError(userMessage: String, logMessage: String) {
        Log.d(TAG, logMessage)
        Toast.makeText(this, userMessage, Toast.LENGTH_SHORT).show()
    }
}
