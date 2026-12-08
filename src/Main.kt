import models.AdventSolver
import solutions.DayFour
import solutions.DayOne
import solutions.DayThree
import solutions.DayTwo

fun main() {
    val calendar: List<AdventSolver> = listOf(DayOne(), DayTwo(), DayThree(), DayFour())
    calendar.forEach { it.runTimed() }
}