package aoc2026

import utils.InputRetrieval

fun main() {
    Day5.execute()
}

private object Day5 {

    fun execute() {
        val input = readInput()
        println("Part 1: ${part1(input)}")
        println("Part 2: ${part2(input)}")
    }

    private fun part1(input: List<Button>): Long {
        // We always want to press 3 buttons
        val numbers = mutableSetOf<Long>()
        input.forEach { button1 ->
            input.forEach { button2 ->
                input.forEach { button3 ->
                    val microwave = Microwave()
                    microwave.pressButton(button1)
                    microwave.pressButton(button2)
                    microwave.pressButton(button3)
                    numbers.add(microwave.value)
                }
            }
        }
        return numbers.sum()
    }

    private fun part2(input: List<Button>): Long {
        // We can press any number of buttons, while the displayed number has less than 4 digits
        val numbers = mutableSetOf(0L)
        var microwaves = mutableSetOf<Microwave>()
        microwaves.add(Microwave())
        while (microwaves.isNotEmpty()) {
            val newMicrowaves = mutableSetOf<Microwave>()
            microwaves.forEach { microwave ->
                input.forEach { button ->
                    newMicrowaves.add(Microwave(microwave.value).apply { pressButton(button) })
                }
            }
            microwaves = newMicrowaves.filter { it.value < 10_000 && !numbers.contains(it.value) }.toMutableSet()
            numbers.addAll(microwaves.map { it.value })
        }
        return numbers.sum()
    }

    private fun readInput(): List<Button> = InputRetrieval.getFile(2026, 5).readLines().first().split(" ")
        .map { Button.parse(it) }

    data class Microwave(var value: Long = 0L) {
        fun pressButton(button: Button) {
            when (button.operation) {
                Operation.APPEND -> {
                    value = value * 10 + button.numbers!!.first()
                }

                Operation.MULTIPLY -> {
                    value *= button.numbers!!.first()
                }

                Operation.DIVIDE -> {
                    value /= button.numbers!!.first()
                }

                Operation.REPLACE -> {
                    val (oldDigit, newDigit) = button.numbers!!
                    value = value.toString().replace(oldDigit.toString(), newDigit.toString()).toLong()
                }

                Operation.OCT -> {
                    value = value.toString(8).toLong()
                }

                Operation.BACKSPACE -> {
                    value /= 10
                }
            }
        }
    }

    data class Button(val operation: Operation, val numbers: List<Int>? = null) {
        companion object {
            fun parse(input: String): Button {
                val cleanInput = input.trim().removePrefix("[").removeSuffix("]")
                return when {
                    cleanInput.contains('*') -> Button(Operation.MULTIPLY, listOf(cleanInput.last().digitToInt()))
                    cleanInput.contains('/') -> Button(Operation.DIVIDE, listOf(cleanInput.last().digitToInt()))
                    cleanInput.contains('o') -> Button(Operation.OCT)
                    cleanInput.contains('b') -> Button(Operation.BACKSPACE)
                    cleanInput.contains("->") -> Button(Operation.REPLACE, listOf(cleanInput.first().digitToInt(), cleanInput.last().digitToInt()))
                    else -> Button(Operation.APPEND, listOf(cleanInput.first().digitToInt()))
                }
            }
        }
    }

    enum class Operation {
        APPEND, MULTIPLY, DIVIDE, REPLACE, OCT, BACKSPACE
    }
}
