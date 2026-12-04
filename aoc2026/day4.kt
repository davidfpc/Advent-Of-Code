package aoc2026

import utils.InputRetrieval

fun main() {
    Day4.execute()
}

private object Day4 {
    private const val UNKNOWN_COLOUR = '?'

    fun execute() {
        val input = readInput()
        println("Part 1: ${part1(input)}")
        println("Part 2: ${part2(input)}")
    }

    private fun part1(input: List<String>): Long {
        return input.sumOf { it.calculateMinBarCodeRepetitionSize() }
    }

    private fun part2(input: List<String>): Long {
        return input.joinToString(separator = "").calculateMinBarCodeRepetitionSize()
    }

    private fun String.calculateMinBarCodeRepetitionSize(): Long {
        // Since the extra letters of the repetition cannot be dropped at the beginning, only at the end,
        // we can just chunk the barcode into increasingly larger sizes and check if there are any conflicting letters in the same position of each chunk
        // For example the repetition 'rgb' does not work for 'brgbrg', but 'rgb' does work for 'rgbr'
        (1..this.length).forEach { size ->
            val parts = this.chunked(size)
            val foundSolution = (0 until size).all { pos ->
                parts.mapNotNull { it.getOrNull(pos) }.toSet().minus(UNKNOWN_COLOUR).size <= 1 // Can be zero, because of the unknown colour
            }
            if (foundSolution) {
                return size.toLong()
            }
        }
        throw Exception("No match found for $this")
    }

    private fun readInput(): List<String> = InputRetrieval.getFile(2026, 4).readLines()
}
