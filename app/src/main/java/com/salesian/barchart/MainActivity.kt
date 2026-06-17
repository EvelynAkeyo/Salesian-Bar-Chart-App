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

    // Define a constant tag for our Log statements
    private val TAG = "MainActivityLog"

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
            // Log the start of the generation process
            Log.d(TAG, "Generate button clicked")

            // Validate all inputs via the extracted helper
            val rawInputs = editTexts.map { it.text.toString() }
            val result = BarChartGenerator.validateInputs(rawInputs)

            if (!result.isValid) {
                Log.d(TAG, "Input error: ${result.errorMessage}")
                Toast.makeText(this, result.errorMessage, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Log validated points
            for (i in players.indices) {
                Log.d(TAG, "Player: ${players[i]}, Points entered: ${result.points[i]}")
            }

            // Build and display the bar chart
            val chart = BarChartGenerator.buildChart(players, result.points)
            tvOutput.text = chart
            tvOutput.visibility = View.VISIBLE
            Log.d(TAG, "Chart generated successfully")
        }

        btnClear.setOnClickListener {
            // Log the clear action
            Log.d(TAG, "Clear button clicked")

            // Clear all input fields
            for (et in editTexts) {
                et.text.clear()
            }

            // Clear the output TextView and hide it
            tvOutput.text = ""
            tvOutput.visibility = View.GONE
            
            Log.d(TAG, "All fields and output cleared")
        }
    }
}
