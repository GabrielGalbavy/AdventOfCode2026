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
        var res = 0
        val treeGrid = input.map { it.toCharArray() }.toTypedArray()

        for (treeY in 0..forestDepth) {
            for (treeX in 0..forestWidth) {
                for (subY in treeY + 1..<forestDepth) {
                    for (subX in treeX + 1..<forestWidth) {
                        if (treeGrid[subX][subY] == '#') {
                            val squareCandidate = getPositions(treeX, treeY, subX - treeX, subY - treeY)
                            var weGotAMatch = true
                            try {
                                squareCandidate.forEach {
                                    if (treeGrid[it.first][it.second] != '#') weGotAMatch = false
                                }
                                if (weGotAMatch) {
                                    res++
                                }
                            } catch (e: Exception) {
                            }
                        }
                    }
                }
            }
        }
        res += solveFirst()
        return res
    }

    fun getPositions(x: Int, y: Int, right: Int, down: Int): Array<Pair<Int, Int>> {
        val firstTree = (x to y)
        val secondTree = (firstTree.first + right to firstTree.second + down)
        val thirdTree = (secondTree.first - down to secondTree.second + right)
        val fourthTree = (thirdTree.first - right to thirdTree.second - down)
        return arrayOf(firstTree, secondTree, thirdTree, fourthTree)
    }
}