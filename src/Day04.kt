import java.io.File
import kotlin.text.forEach

fun main() {
    val input = File("resources/day04/input.txt").readLines()

    val part1Result = input.sumOf { minNumberOfChars(it) }
    println("Part1: $part1Result")

    val start = System.currentTimeMillis()
    val part2Result = minNumberOfChars(input.joinToString(separator = ""))
    println("Part2: $part2Result")
    val timeToProcess = (System.currentTimeMillis()-start)/1000
    println("Took: $timeToProcess")
}

fun minimumNumberOfChars(line:String):Int {
    return fullSetOfPossibleOrders(line)
        .map { minimise(it) }
        .map { it.length }
        .sorted()
        .min()
}

fun fullSetOfPossibleOrders(line:String):List<String> {
    val indexOfWildcard = line.indexOfFirst{it=='?'}
    if (indexOfWildcard == -1) return listOf(line)
    return "roygbv"
        .map { line.replaceFirst('?', it)}
        .flatMap { fullSetOfPossibleOrders(it) }
}

fun minimise(line:String):String {
    return line.indices
        .map { line.substring(0..it) }
        .filter { thisPatternRepeats(it, line) }
        .minByOrNull { it.length }!!
}

fun thisPatternRepeats(toTest:String, line:String): Boolean {
    val repeat = (line.length/toTest.length)+1
    val repeatedStr = (1..repeat).joinToString(separator = "") { toTest }.substring(line.indices)
    return repeatedStr == line
}

//fun minNumberOfChars(line:String):Int {
//    return line.indices
//        .map { line.substring(0..it) }
//        .first { thisWildcardPatternRepeats(it, line) }
//        .length
//}

fun thisWildcardPatternRepeats(toTest:String, line:String): Boolean {
    val windows = line.windowed(size = toTest.length, step = toTest.length)
    val potentialMatch = windows.all { window ->
        window.zip(toTest).all {
            it.first==it.second || it.first == '?' || it.second == '?'
        }
    }

    if (!potentialMatch) return false

    return fullSetOfPossibleOrders(toTest)
        .any { testLine ->
            line.chunked(testLine.length)
                .all { window -> match(testLine, window) }
        }

}
fun match(toTest:String, window:String)=toTest.zip(window).all { it.first == it.second || it.second ==  '?' }

fun minNumberOfChars(line:String) =
    (1..line.length).first {patternMatchChunks(line.chunked(it))}

fun patternMatchChunks(chunks:List<String>): Boolean {
    val pattern = chunks.first().toMutableList()
    return chunks.all { chunk ->
        chunk.mapIndexed { index, ch ->
            if(pattern[index] == '?') {
                pattern[index] = ch
                true
            } else if(ch != '?' && ch != pattern[index]) {
                false
            } else {
                true
            }
        }.all { it }

    }
}