import java.io.File
import kotlin.text.forEach

fun main() {
    val input = File("resources/day03/input.txt").readLines()

    val map = input.map { it.toCharArray().toTypedArray() }.toTypedArray()
    var squares = 0

    map.forEachIndexed { iy, y ->
        y.forEachIndexed { ix, x ->
            if (x == '#') {
                val remainingChars = y.copyOfRange(ix+1, y.size)
                remainingChars.forEachIndexed { ir, r ->
                    if(r == '#') {
                        val distance = ir+1
                        val yIndexToCheck = iy+distance
                        if(yIndexToCheck < map.size && map[yIndexToCheck][ix] == '#' && map[yIndexToCheck][ix+ir+1] == '#') {
                            squares++
                        }
                    }
                }
            }
        }
    }

    println("Part1: $squares")

    // part 2
    squares = 0
    val coordsOfTrees = mutableSetOf<Pair<Int,Int>>()

    map.forEachIndexed { iy, y ->
        y.forEachIndexed { ix, x ->
            if (x == '#') {
                coordsOfTrees.add(Pair(ix,iy))
            }
        }
    }

    val xRange = 0..map[0].size-1
    val yRange = 0..map.size-1
    map.forEachIndexed { iy, y ->
        y.forEachIndexed { ix, x ->
            if (x == '#') {
                val coordsToCheck = coordsOfTrees.filter { it.first > ix && it.second >= iy }
                coordsToCheck.forEach {
                    val dx = it.first - ix
                    val dy = it.second - iy

                    val brx = it.first-dy
                    val bry = it.second+dx
                    val blx = brx-dx
                    val bly = bry-dy

                    if (brx in xRange && blx in xRange && bry in yRange && bly in yRange && map[bry][brx]=='#' && map[bly][blx]=='#') {
                        squares++
                    }
                }
            }
        }
    }

    println("Part2: $squares")
}

