package solutions

import models.AdventSolver
import java.io.File

class DayOne : AdventSolver() {
    override val dayNumber: String = "1"
    override val inputPath: File = File("src/input/day1.txt")

    override fun solveFirst(): Int {
        var res = 1
        backEndLogic().takeLast(3).forEach { res *= it.first }
        return res
    }

    override fun solveSecond(): Int {
        var res = 1
        backEndLogic().take(3).forEach { res *= it.first }
        return res
    }

    fun backEndLogic(): MutableList<Pair<Int, Int>> {
        val input = inputPath.readText().removePrefix("\uFEFF").trim().split(Regex("\\s+")).map { it.toInt() }.sorted()
            .toMutableList()
        val dataSet: MutableList<Pair<Int, Int>> = mutableListOf()
        var lastId = input.first()
        var size = 0

        input.add(-1) // last line is not logged into dataset
        input.forEach { id ->
            if (id == lastId) {
                size++
            } else {
                dataSet.add(lastId to size)
                lastId = id
                size = 1
            }
        }
        dataSet.sortBy { it.second }
        return dataSet
    }
}