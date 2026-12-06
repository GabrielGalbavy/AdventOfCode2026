package models

import java.io.File
import kotlin.time.measureTimedValue


/**
 * Abstract class model for Advent Of Code solutions
 *
 * See `https://adventofcode.com` for more info
 */
abstract class AdventSolver {
    abstract val dayNumber: String
    private fun printSeparator() {
        print("\n===============| Day no. $dayNumber |===============\n")
    }

    /**
     * Contains `File` instance of dedicated `input file`
     */
    abstract val inputPath: File

    /**
     * Actual `solution algorithm` for defined `Advent Day`
     */
    abstract fun solveFirst(): Int
    abstract fun solveSecond(): Int

    /**
     * Runs `solve()` fun while tracking time of computing
     */
    fun runTimed() {
        printSeparator()
        try {
            val (resultFirst, durationFirst) = measureTimedValue { solveFirst() }
            println("First Solution \n Res: $resultFirst | Solved within $durationFirst")
        } catch (e: Exception) {
            println("Error: ${e.message}")
        }

        try {
            val (resultSecond, durationSecond) = measureTimedValue { solveSecond() }
            println("Second Solution \n Res: $resultSecond | Solved within $durationSecond")
        } catch (e: Exception) {
            println("Error: ${e.message}")
        }
        return
    }
}