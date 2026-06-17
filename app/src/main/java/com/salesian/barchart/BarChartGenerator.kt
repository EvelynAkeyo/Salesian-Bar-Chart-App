package com.salesian.barchart

/**
 * Shared utility for building text-based bar charts from player/score data.
 */
object BarChartGenerator {

    private const val NAME_PAD_LENGTH = 5

    fun generate(players: List<String>, points: List<Int>): String {
        val builder = StringBuilder("Points for Game\n\n")

        for (i in players.indices) {
            val paddedName = players[i].padEnd(NAME_PAD_LENGTH)
            val bar = "*".repeat(points[i])
            builder.append(paddedName).append(bar).append("\n")
        }

        return builder.toString().trimEnd()
    }
}
