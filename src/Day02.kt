import java.io.File
import kotlin.text.forEach

fun main() {
    val input = File("resources/day02/part1.txt").readText()
    println("Part1: ${part1(input)}")

    println("Part2: ${part2(input)}")
}

fun part2(inputStr:String): Int {
    val grouped = inputStr.groupBy { it }
    val maxArranged = maxArranged(grouped)
    println(maxArranged)
    return part1(maxArranged)
}

fun maxArranged(grouped: Map<Char, List<Char>>) = "rvbgyo".flatMap {
    grouped.getOrDefault(it, emptyList())
}.joinToString(separator = "")

fun part1(inputStr:String): Int {
    var indexInColours = 0

    inputStr.forEach {
        val currentColour = colourFromIndex(indexInColours)
        val dist = distanceBetweenChars(currentColour, it)
        indexInColours += dist
//        println("distance from $currentColour to $it is $dist")
    }

    return indexInColours
}

fun distanceBetweenChars(c1: Char, c2: Char): Int {
    val pattern = "roygbv"
    val i1 = pattern.indexOf(c1)
    val i2 = pattern.indexOf(c2)
    val diff = i2 - i1

    return if (diff >0) diff else diff + 6
}

fun colourFromIndex(index:Int): Char {
    val mod = index % 6
    return when(mod) {
        0 -> 'r'
        1 -> 'o'
        2 -> 'y'
        3 -> 'g'
        4 -> 'b'
        else -> 'v'
    }
}