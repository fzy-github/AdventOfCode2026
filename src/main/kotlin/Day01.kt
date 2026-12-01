import kotlin.math.max


fun main() {
    println("Part 1: ${part1()}")
    println("Part 2: ${part2()}")
}

fun part1(): Int {
    val input = readInput("day_01.txt").map { it.toInt() }
    val freq = HashMap<Int, Int>()
    input.forEach { 
        if (freq.containsKey(it)) {
            freq[it] = freq[it]!! + 1
        } else {
            freq[it] = 1
        }
    }

    var result = 1
    for(i in 0..2) {
        val maxElement = freq.maxBy { it.value }
        result *= maxElement.key
        freq.remove(maxElement.key)
    }
    
    return result
}

fun part2(): Int {
    val input = readInput("day_01.txt").map { it.toInt() }
    val freq = HashMap<Int, Int>()
    input.forEach { 
        if (freq.containsKey(it)) {
            freq[it] = freq[it]!! + 1
        } else {
            freq[it] = 1
        }
    }

    var result = 1
    for(i in 0..2) {
        val maxElement = freq.minBy { it.value }
        result *= maxElement.key
        freq.remove(maxElement.key)
    }
    
    return result
}