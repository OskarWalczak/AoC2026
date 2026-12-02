fun main() {
    
    val waypointOrder = "roygbv"
    val waypointDistances = mutableMapOf<Pair<Char, Char>, Int>()
    
    for (c in waypointOrder) {
        val currIndex = waypointOrder.indexOf(c)
        for (c2 in waypointOrder) {
            var otherIndex = waypointOrder.indexOf(c2)
            if (otherIndex - currIndex <= 0){
                otherIndex += 6
            }
            waypointDistances[Pair(c, c2)] = otherIndex - currIndex
        }
    }
    
//    println(waypointDistances)
    
    fun part1(input: List<String>): Long {
        var previousLetter = 'r'
        var sum = 0L
        
        val instructions = input[0]
        
        for (c in instructions) {
            sum += waypointDistances[Pair(previousLetter, c)]!!
            previousLetter = c
        }
        
        return sum
    }

    fun part2(input: List<String>): Long {
        val frequencyMap = mutableMapOf<Char, Int>()
        for (c in waypointOrder) {
            frequencyMap[c] = 0
        }
        val instructions = input[0]
        
        for (c in instructions) {
            frequencyMap[c] = frequencyMap[c]!! + 1
        }
        
        val newLetterOrder = mutableListOf<Char>('r')
        
        while (newLetterOrder.size < waypointOrder.length) {
            val currentLetter = newLetterOrder.last()
            val distances = waypointDistances.filter { (key, _) -> key.first == currentLetter && key.second != currentLetter }
            val furthestLetter = distances.maxBy { it.value }.key.second
            newLetterOrder.add(furthestLetter)
        }
        
        var sum = 0L
        
        var previousLetter = 'r'
        for (c in newLetterOrder) {
            val freq = frequencyMap[c]!!
            sum += (freq - 1) * 6
            sum += waypointDistances[Pair(previousLetter, c)]!!
            previousLetter = c
        }
        
        return sum
    }

    val testInput = readInput("Day02_test")
    check(part1(testInput) == 16L)

    val input = readInput("Day02")
    part1(input).println()
    part2(input).println()
}
