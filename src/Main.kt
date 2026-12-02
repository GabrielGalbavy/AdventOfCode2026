import models.AdventSolver
import solutions.DayOne
import solutions.DayTwo

fun main() {
    val calendar: List<AdventSolver> = listOf(DayOne(), DayTwo())
    calendar.forEach { it.runTimed() }
}