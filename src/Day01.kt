import java.io.File

fun main() {
    val part1Input = File("resources/day01/part1.txt")
    val idsToFrequency = mutableMapOf<Int, Int>()
    val ints = part1Input.readLines().map { it.toInt() }
    for (i in ints) {
        val frequency = idsToFrequency[i] ?: 0
        idsToFrequency[i] = frequency+1
    }
    val mostCommon = idsToFrequency.entries.sortedByDescending { it.value }.take(3).map { it.key }
    println("Most Common = "+mostCommon[0]*mostCommon[1]*mostCommon[2])
    val leastCommon = idsToFrequency.entries.sortedBy { it.value }.take(3).map { it.key }
    println("Lest Common = "+leastCommon[0]*leastCommon[1]*leastCommon[2])
}
