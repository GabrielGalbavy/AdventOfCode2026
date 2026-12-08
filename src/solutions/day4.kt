package solutions

import models.AdventSolver
import java.io.File

class DayFour : AdventSolver() {
    override val dayNumber: String = "4"
    override val inputPath: File = File("src/input/day4.txt")
    val codes = inputPath.readText().removePrefix("\uFEFF").trim().split(Regex("\\s+"))

    override fun solveFirst(): Int {
        var res = 0
        val emptyPatter = """\?+""".toRegex()

        codes.forEachIndexed { lineNum, barcode ->
            if (barcode.matches(emptyPatter)) { // empty barcode, we can print anything
                res++
            } else {
                val uniqueColors = mutableListOf<Char>()
                barcode.forEach { if (!uniqueColors.contains(it) && it != '?') uniqueColors.add(it) }

                if (uniqueColors.count() == 1) { // only one color in barcode, we need only 1 instr
                    res++
                } else {

                    loop@ for (segmentLength in 2..barcode.length) {
                        val segments = barcode.chunked(segmentLength)
                        val pattern = CharArray(segmentLength)

                        segments.forEach { segment ->
                            segment.forEachIndexed { index, c ->
                                if (c == '?') { // we dont care about this
                                } else { // we got color
                                    if (pattern[index] == '\u0000' || pattern[index] == '?') { // first iteration or we can put anything there
                                        pattern[index] = c
                                    } else { // we know pattern does already have a color at this slot
                                        if (pattern[index] == c) {// color follows patter, do nothing
                                        } else { // pattern does not work with this length, skip round
                                            continue@loop
                                        }
                                    }
                                }
                            }
                        }
                        res += segmentLength
                        break@loop
                    }
                }
            }
        }
        return res
    }

    override fun solveSecond(): Int {
        return -1
    }
}