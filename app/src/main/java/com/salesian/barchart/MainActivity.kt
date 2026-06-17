package com.salesian.barchart

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.salesian.barchart.BuildConfig

class MainActivity : AppCompatActivity() {

    private val TAG = "MainActivityLog"
    private val MAX_POINTS = 100

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize UI components
        val etArt = findViewById<EditText>(R.id.etArt)
        val etBob = findViewById<EditText>(R.id.etBob)
        val etCal = findViewById<EditText>(R.id.etCal)
        val etDan = findViewById<EditText>(R.id.etDan)
        val etEli = findViewById<EditText>(R.id.etEli)
        
        val btnGenerate = findViewById<Button>(R.id.btnGenerate)
        val btnClear = findViewById<Button>(R.id.btnClear)
        val tvOutput = findViewById<TextView>(R.id.tvOutput)

        // Requirement: Store player names in a list
        val players = listOf("Art", "Bob", "Cal", "Dan", "Eli")
        
        // Requirement: Store corresponding EditText references in a list
        val editTexts = listOf(etArt, etBob, etCal, etDan, etEli)

        btnGenerate.setOnClickListener {
            if (BuildConfig.DEBUG) Log.d(TAG, "Generate button clicked")

            val pointsList = mutableListOf<Int>()

            // Loop through EditTexts to read inputs and validate
            for (i in editTexts.indices) {
                val et = editTexts[i]
                val playerName = players[i]
                val inputStr = et.text.toString().trim()

                if (inputStr.isEmpty()) {
                    if (BuildConfig.DEBUG) Log.d(TAG, "Input error: Empty field for player $playerName")
                    Toast.makeText(this, "Please enter points for all players", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                try {
                    val points = inputStr.toInt()

                    if (points < 0) {
                        if (BuildConfig.DEBUG) Log.d(TAG, "Input error: Negative points for player $playerName")
                        Toast.makeText(this, "Points cannot be negative", Toast.LENGTH_SHORT).show()
                        return@setOnClickListener
                    }

                    if (points > MAX_POINTS) {
                        if (BuildConfig.DEBUG) Log.d(TAG, "Input error: Points exceed max for player $playerName")
                        Toast.makeText(this, "Points cannot exceed $MAX_POINTS", Toast.LENGTH_SHORT).show()
                        return@setOnClickListener
                    }

                    if (BuildConfig.DEBUG) Log.d(TAG, "Player: $playerName, Points entered: $points")
                    pointsList.add(points)

                } catch (e: NumberFormatException) {
                    if (BuildConfig.DEBUG) Log.d(TAG, "Input error: Invalid number format for player $playerName")
                    Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }
            }

            // If we reach here, all inputs are valid. Now generate the bar chart.
            val chartBuilder = StringBuilder()
            
            // Add the header matching Figure 1
            chartBuilder.append("Points for Game\n\n")

            // Requirement: Use a for loop to build the asterisk string for each player
            for (i in players.indices) {
                val playerName = players[i]
                val points = pointsList[i]

                // Requirement: Use padEnd to left-pad/align the name. 
                // E.g., pad to length of 5 so the asterisks start neatly
                val paddedName = playerName.padEnd(5, ' ')

                // Build asterisk string using repeat block
                val asteriskBuilder = java.lang.StringBuilder()
                repeat(points) {
                    asteriskBuilder.append("*")
                }
                val asteriskString = asteriskBuilder.toString()

                if (BuildConfig.DEBUG) Log.d(TAG, "Player: $playerName, Asterisk String: $asteriskString")

                // Append the formatted line to the chart
                chartBuilder.append(paddedName).append(asteriskString).append("\n")
            }

            // Display the output and make TextView visible
            tvOutput.text = chartBuilder.toString().trimEnd() // Remove trailing newline
            tvOutput.visibility = View.VISIBLE
            if (BuildConfig.DEBUG) Log.d(TAG, "Chart generated successfully")
        }

        btnClear.setOnClickListener {
            if (BuildConfig.DEBUG) Log.d(TAG, "Clear button clicked")

            // Clear all input fields
            for (et in editTexts) {
                et.text.clear()
            }

            // Clear the output TextView and hide it
            tvOutput.text = ""
            tvOutput.visibility = View.GONE
            
            if (BuildConfig.DEBUG) Log.d(TAG, "All fields and output cleared")
        }
    }
}
