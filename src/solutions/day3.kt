package solutions

import models.AdventSolver
import java.io.File

class DayThree : AdventSolver() {
    override val dayNumber: String = "3"
    override val inputPath: File = File("src/input/day3.txt")
    val input = inputPath.readText().removePrefix("\uFEFF").trim().split(Regex("\\s+"))
    val forestWidth = input[0].length
    val forestDepth = input.size
    override fun solveFirst(): Int {
        var res = 0
        input.forEachIndexed { lineNumber, line ->
            // get all tree positions in single line
            val treesToCheck: MutableList<Int> = mutableListOf()
            line.forEachIndexed { index, char -> if (char == '#') treesToCheck.add(index) }

            // iterate from left to right through each tree
            treesToCheck.forEachIndexed { firstTreeIndex, firstTreePos ->
                val remainingTrees = treesToCheck.drop(firstTreeIndex + 1)

                // check each possible tree pair
                remainingTrees.forEachIndexed { secondTreeIndex, secondTreePos ->
                    try {
                        // second line that must have same two trees to complete the square
                        val secondLine = input[lineNumber + secondTreePos - firstTreePos]
                        if (secondLine[firstTreePos] == '#' && secondLine[secondTreePos] == '#') {
                            res++ // we found our square
                        }
                    } catch (e: Exception) {
                        // try catch to filter out of bounds cases at the end of input
                    }
                }
            }
        }

        return res
    }


    override fun solveSecond(): Int {
        val treeGrid = input.map { it.toCharArray() }.toTypedArray()

        for (treeY in 0..forestDepth) {
            for (treeX in 0..forestWidth) {
                // we iterate through each tree on the map
                // now we need to try every other tree that is located east from our current tree, up and down with checkRotation fun
            }
        }


        return -1
    }

    fun checkRotation(x: Int, y: Int, right: Int, down: Int): Boolean {
        // we take initial position of a tree, and with vectors we locate candidate for a corner
        // we check each corner by updating the initial pos to checked corner
        // once we find 4 corners, we have a square
        TODO()
    }
}