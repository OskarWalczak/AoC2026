import java.util.ArrayDeque

fun main() {
    
    fun Int.oct(): Int {
        return this.toString(8).toInt()
    }
    
    fun Int.substitute(num: Int, other: Int): Int {
        return this.toString().replace(num.digitToChar(), other.digitToChar()).toInt()
    }
    
    fun Int.backspace(): Int {
        return this.div(10)
    }
    
    fun Int.applyButton(button: String): Int {
        var newNum = 0
        if (button == "bksp") {
            newNum = this.backspace()
        }
        if (button == "oct") {
            newNum = this.oct()
        }
        if (button.contains("->")) {
            val digits = button.split("->")
            newNum = this.substitute(digits[0].toInt(), digits[1].toInt())
        }
        if (button.contains("/")) {
            val digit = button[1].toString().toInt()
            newNum = this.div(digit)
        }
        if (button.contains("*")) {
            val digit = button[1].toString().toInt()
            newNum = this.times(digit)
        }
        if (button.toIntOrNull() != null) {
            val digit = button.toInt()
            newNum = this.times(10).plus(digit)
        }

        return if (newNum > 9999){ this } else { newNum }
    }
    
    fun part1(input: List<String>): Long {
        val buttons = input[0].split(" ").map { it.trim('[', ']') }
        val reached = mutableListOf<Int>()
        
        for (button1 in buttons) {
            for (button2 in buttons) {
                for (button3 in buttons) {
                    var display = 0
                    
                    display = display.applyButton(button1)
                    if (!reached.contains(display)){
                        reached.add(display)
                    }
                    display = display.applyButton(button2)
                    if (!reached.contains(display)){
                        reached.add(display)
                    }
                    display = display.applyButton(button3)
                    if (!reached.contains(display)){
                        reached.add(display)
                    }
                }
            }
        }
        
        return reached.sum().toLong()
    }
    
    fun part2(input: List<String>): Long {
        val buttons = input[0].split(" ").map { it.trim('[', ']') }
        val reachabilityMap = mutableMapOf<Int, MutableSet<Int>>()
        
        for (disp in 0 .. 9999) {
            reachabilityMap[disp] = mutableSetOf()
            for (button in buttons) {
                reachabilityMap[disp]!!.add(disp.applyButton(button))
            }
        }
        
        val reachableNumbers = mutableSetOf<Int>()
        val numbersToProcess = ArrayDeque(listOf(0))
        val alreadyProcessed = mutableSetOf<Int>()
        
        while (numbersToProcess.isNotEmpty()) {
            val current = numbersToProcess.removeFirst()
            reachableNumbers.addAll(reachabilityMap[current]!!)
            if (!alreadyProcessed.contains(current)) {
                numbersToProcess.addAll(reachabilityMap[current]!!)
                alreadyProcessed.add(current)
            }
        }
        
        return reachableNumbers.sumOf { it.toLong() }
    }

    val testInput = readInput("Day05_test")
    check(part1(testInput) == 4268L)
    check(part2(testInput) == 35332647L)

    val input = readInput("Day05")
    part1(input).println()
    part2(input).println()
}
