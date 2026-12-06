package solutions

import models.AdventSolver
import java.io.File

class DayTwo : AdventSolver() {
    override val dayNumber: String = "2"
    override val inputPath: File = File("src/input/day2.txt")
    var input = inputPath.readText().removePrefix("\uFEFF").trim().toCharArray()
    val off = mapOf('r' to 5, 'o' to 4, 'y' to 3, 'g' to 2, 'b' to 1, 'v' to 0)
    val dist = mapOf('r' to 1, 'o' to 2, 'y' to 3, 'g' to 4, 'b' to 5, 'v' to 6)
    var pos: Char = 'r'

    override fun solveFirst(): Int {
        var res = 0
        input.forEach { // calculating distance to the next target, we either move in chunk or we skip it and add offset
            res += if (off[it]!! < off[pos]!!) dist[it]!! - dist[pos]!! else off[pos]!! + dist[it]!!; pos = it
        }
        pos = 'r'; return res
    }

    override fun solveSecond(): Int {
        val customOrder = off.keys.reversed().toMutableList().apply { dropLast(1); addFirst('r') }
        // reordering each instruction to "worst case scenario" from distance perspective
        input = input.sortedBy { char ->
            val index = customOrder.indexOf(char)
            if (index == -1) Int.MAX_VALUE else index
        }.toCharArray()

        return solveFirst()
    }
}