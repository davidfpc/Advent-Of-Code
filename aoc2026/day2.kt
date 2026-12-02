package aoc2026

import utils.InputRetrieval

fun main() {
    Day2.execute()
}

private object Day2 {

    private val WAYPOINTS = listOf('r', 'o', 'y', 'g', 'b', 'v')

    fun execute() {
        val input = readInput()
        println("Part 1: ${part1(input)}")
        println("Part 2: ${part2(input)}")
    }

    private fun part1(input: String): Long {
        var index = 0
        var distance = 0L
        input.forEach { instruction: Char ->
            distance += distanceTo(index, instruction)
            index = WAYPOINTS.indexOf(instruction)
        }
        return distance
    }

    private fun part2(input: String): Long {
        val countPerColour = input.groupingBy { it }.eachCount().toMutableMap()
        var index = 0
        var distance = 0L
        while (countPerColour.isNotEmpty()) {
            val farthestColour = countPerColour.keys.maxBy { distanceTo(index, it) }
            // Move to the farthest colour
            distance += distanceTo(index, farthestColour)
            // If there are any more of that colour, add them all, since that is always the farthest colour
            if (countPerColour[farthestColour]!! > 1) {
                distance += (countPerColour[farthestColour]!! - 1) * WAYPOINTS.size
            }
            countPerColour.remove(farthestColour)
            index = WAYPOINTS.indexOf(farthestColour)
        }
        return distance
    }

    /**
     * The distance is the distance from the current index to the next instruction, wrapping around if necessary
     */
    private fun distanceTo(currentPos: Int, to: Char): Int {
        return WAYPOINTS.indexOf(to) - currentPos + if (WAYPOINTS.indexOf(to) <= currentPos) WAYPOINTS.size else 0
    }

    private fun readInput(): String = InputRetrieval.getFile(2026, 2).readLines().first()
}
