import models.AdventSolver
import solutions.DayOne
import solutions.DayThree
import solutions.DayTwo

fun main() {
    val calendar: List<AdventSolver> = listOf(DayOne(), DayTwo(), DayThree())
    calendar.forEach { it.runTimed() }
}