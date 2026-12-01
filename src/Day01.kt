fun main() {
    fun part1(input: List<String>): Long {
        val idFrequency = mutableMapOf<Int, Int>()
        input.forEach { idFrequency[it.toInt()] = idFrequency.getOrDefault(it.toInt(), 0) + 1 }

        val sortedMap = idFrequency.toList().sortedBy { (_, value) -> -value }.toMap()
        
        val first = sortedMap.keys.toList()[0].toLong()
        val second = sortedMap.keys.toList()[1].toLong()
        val third = sortedMap.keys.toList()[2].toLong()
        
        return first.times(second).times(third)
    }

    fun part2(input: List<String>): Long {
        val idFrequency = mutableMapOf<Int, Int>()
        input.forEach { idFrequency[it.toInt()] = idFrequency.getOrDefault(it.toInt(), 0) + 1 }

        val sortedMap = idFrequency.toList().sortedBy { (_, value) -> value }.toMap()

        val first = sortedMap.keys.toList()[0].toLong()
        val second = sortedMap.keys.toList()[1].toLong()
        val third = sortedMap.keys.toList()[2].toLong()

        return first.times(second).times(third)
    }

    // Test if implementation meets criteria from the description, like:
//    check(part1(listOf("test_input")) == 186276L)

    // Or read a large test input from the `src/Day01_test.txt` file:
    val testInput = readInput("Day01_test")
    check(part1(testInput) == 186276L)
    check(part2(testInput) == 193050L)

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day01")
    part1(input).println()
    part2(input).println()
}
