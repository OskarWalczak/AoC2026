fun main() {
    fun part1(input: List<String>): Long {
        return input.size.toLong()
    }

    fun part2(input: List<String>): Long {
        return input.size.toLong()
    }

    val testInput = readInput("Day0_test")
    check(part1(testInput) == 1L)

    val input = readInput("Day0")
    part1(input).println()
    part2(input).println()
}
