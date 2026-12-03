import kotlin.math.min

fun main() {
    
    
    fun part1(input: List<String>): Long {
        var numberOfSquares = 0L
        for (y in input.indices) {
            for (x in input[y].indices) {
                if (input[y][x] == '#') {
                    for (side in 1 until min(input.size - y, input[y].length - x)) {
                        if (input[y+side][x] == '#' && input[y][x+side] == '#' && input[y+side][x+side] == '#') {
                            numberOfSquares++
                        }
                    }
                }
            }
        }
//        println(numberOfSquares)
        return numberOfSquares
    }

    fun part2(input: List<String>): Long {
        var numberOfSquares = 0L
        for (y in input.indices) {
            for (x in input[y].indices) {
                for (side in 1 until min(input.size * 2, input[y].length * 2)) {
                    for (rotation in 0 until side) {
                        if (y >= 0 && y < input.size && y+rotation >= 0 && y+rotation < input.size && y+side >=0 && y+side < input.size && y+side-rotation >= 0 && y+side-rotation < input.size) {
                            if (x >= 0 && x < input[y].length && x+rotation >= 0 && x+rotation < input[y].length && x+side >=0 && x+side < input[y].length && x+side-rotation >=0 && x+side-rotation < input[y].length) {
                                if (input[y][x+rotation] == '#' && input[y+rotation][x+side] == '#' && input[y+side][x+side-rotation] == '#' && input[y+side-rotation][x] == '#'){
                                    numberOfSquares++
                                } 
                            }
                        }
                    }
                }
            }
        }
//        println(numberOfSquares)
        return numberOfSquares
    }

    val testInput = readInput("Day03_test")
//    check(part1(testInput) == 30L)
    check(part2(testInput) == 196L)

    val input = readInput("Day03")
    part1(input).println()
    part2(input).println()
}
