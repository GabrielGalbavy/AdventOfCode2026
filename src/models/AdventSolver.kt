package models

import kotlin.time.measureTimedValue


/**
 * Abstract class model for Advent Of Code solutions
 *
 * See `https://adventofcode.com` for more info
 */
abstract class AdventSolver {

    /**
     * Actual `solution algorithm` for defined `Advent Day`
     */
    abstract fun solveFirst(): UInt
    abstract fun solveSecond(): UInt

    /**
     * Runs `solve()` fun while tracking time of computing
     */
    fun runTimed() {
        try {
            val (resultFirst, durationFirst) = measureTimedValue { solveSecond() }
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