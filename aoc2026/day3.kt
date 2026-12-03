package aoc2026

import utils.InputRetrieval

fun main() {
    Day3.execute()
}

private object Day3 {
    private const val TREE = '#'

    fun execute() {
        val input = readInput()
        println("Part 1: ${part1(input)}")
        println("Part 2: ${part2(input)}")
    }

    private fun part1(input: List<String>): Long {
        var squareCount = 0L
        input.forEachIndexed { lineIndex, line ->
            line.forEachIndexed { columnIndex, char ->
                if (char == TREE) {
                    // It's a tree, check neighbors for squares
                    line.substring(columnIndex + 1).forEachIndexed { index, ch ->
                        if (ch == TREE) {
                            // Found a tree to the right, check below
                            if (input.getPos(lineIndex + index + 1, columnIndex) == TREE
                                && input.getPos(lineIndex + index + 1, columnIndex + index + 1) == TREE
                            ) {
                                // println("Found square at ($lineIndex, $columnIndex) with size ${index + 1}")
                                squareCount++
                            }
                        }
                    }
                }
            }
        }
        return squareCount
    }

    private fun part2(input: List<String>): Long {
        var squareCount = 0L
        input.forEachIndexed { lineIndex, line ->
            line.forEachIndexed { columnIndex, char ->
                if (char == TREE) {
                    // It's a tree, check neighbors for squares
                    (0 until (line.length - lineIndex)).forEach { lineDelta ->
                        (1 until (line.length - lineIndex - lineDelta)).forEach { columnDelta ->
                            if (input.getPos(lineIndex + lineDelta, columnIndex + columnDelta) == TREE) {
                                // Found another tree, check other positions for square
                                if (input.getPos(lineIndex + columnDelta, columnIndex - lineDelta) == TREE
                                    && input.getPos(lineIndex + columnDelta + lineDelta, columnIndex + columnDelta - lineDelta) == TREE
                                ) {
                                    // println("Found square at ($columnIndex, $lineIndex) with delta ($lineDelta, $columnDelta)")
                                    squareCount++
                                }
                            }
                        }
                    }
                }
            }
        }
        return squareCount
    }

    private fun List<String>.getPos(line: Int, column: Int): Char {
        if (line < 0 || line >= this.size) return '.'
        if (column < 0 || column >= this[line].length) return '.'
        return this[line][column]
    }

    private fun readInput(): List<String> = InputRetrieval.getFile(2026, 3).readLines()
}
