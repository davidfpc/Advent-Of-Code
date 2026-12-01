package aoc2026

import utils.InputRetrieval

fun main() {
    Day1.execute()
}

private object Day1 {
    fun execute() {
        val input = readInput()
        println("Part 1: ${part1(input)}")
        println("Part 2: ${part2(input)}")
    }

    private fun part1(input: List<Long>): Long {
        return input.groupBy { it }.entries.sortedByDescending { it.value.size }.take(3).map { it.key }.fold(1L) { acc, e -> acc * e }
    }

    private fun part2(input: List<Long>): Long {
        return input.groupBy { it }.entries.sortedBy { it.value.size }.take(3).map { it.key }.fold(1L) { acc, e -> acc * e }
    }

    private fun readInput(): List<Long> = InputRetrieval.getFile(2026, 1).readLines().map { it.toLong() }
}
