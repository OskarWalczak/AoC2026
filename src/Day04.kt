fun main() {

    fun Char.isEquivalent(other: Char?): Boolean {
        return this == other || this == '?' || other == '?'
    }

    fun String.isEquivalent(other: String): Boolean {
        if (this.length != other.length){
            return false
        }

        if (this == other){
            return true
        }

        for (i in this.indices) {
            if (!this[i].isEquivalent(other[i])){
                return false
            }
        }

        return true
    }
    
    fun String.builds(other: String): Boolean {
        val multiplier = other.length.div(this.length) + 1
        var built = ""
        
        for (i in 1 .. multiplier){
            built += this
        }
        
        built = built.substring(0, other.length)
        
        if (!built.isEquivalent(other)){
            return false
        }
        
        val otherPadded = other.padEnd(other.length + this.length - (other.length % this.length), '?')
        
        val chunks = otherPadded.chunked(this.length)
        for (i in 0 until chunks.size - 1) {
            for (j in i+1 until chunks.size) {
                if (!chunks[i].isEquivalent(chunks[j])){
                    return false
                }
            }
        }
        
        return true
    }
    
    
    fun part1(input: List<String>): Long {
        var sum = 0L
        for (line in input) {
            for (len in 1 .. line.length){
                val substring = line.substring(0, len)
                if (substring.builds(line)){
                    sum += len
                    break
                }
            }
        }
        
        return sum
    }

    fun part2(input: List<String>): Long {
        val fullBarcode = input.joinToString(separator = "")
        
        for (len in 1 .. fullBarcode.length) {
            val substring = fullBarcode.substring(0, len)
            if (substring.builds(fullBarcode)){
                return len.toLong()
            }
        }
        
        return 0L
    }

    val testInput = readInput("Day04_test")
//    check(part1(testInput) == 16L)
    check(part2(testInput) == 16L)

    val input = readInput("Day04")
    part1(input).println()
    part2(input).println()
}
