package solutions

import models.AdventSolver
import java.io.File

class DayFive : AdventSolver() {
    override val dayNumber: String = "5"
    override val inputPath: File = File("src/input/day5.txt")

    val ops = inputPath.readText().removePrefix("\uFEFF").replace("[\\[\\]]".toRegex(), "").split(" ")
    val startingPoints = ops.filter { it.length == 1 || it.contains('>') && it[0] == '0' }
    val opsCount = ops.size
    var opsCounter = 0
    override fun solveFirst(): Int {
        val possibleNumbers = mutableListOf<Int>()
        var res = 0
        startingPoints.forEach { startingPoint ->
            val localOperation = if (startingPoint.contains('>')) {
                startingPoint.last().toString()
            } else {
                startingPoint
            }

            ops.forEach { firstOp ->
                if (localOperation.contains('>')) {
                    possibleNumbers.add(performOperation(firstOp, localOperation.last().toString()).toInt())
                } else {
                    possibleNumbers.add(performOperation(firstOp, localOperation).toInt())
                }
                opsCounter++
                ops.forEach { secondOp ->
                    possibleNumbers.add(performOperation(secondOp, performOperation(firstOp, localOperation)).toInt())
                    opsCounter++
                }
            }
        }
        possibleNumbers.distinct().forEach { res += it }
        return res
    }

    override fun solveSecond(): Int {/*
        val possibleNumbers = mutableListOf<Int>()
        var res = 0
        val randomSrc = Random

        startingPoints.forEach { startingPoint ->
            val localOperation = if (startingPoint.contains('>')) {
                startingPoint.last().toString()
            } else {
                startingPoint
            }

            println("runnings calcs for $localOperation")

            for (i in 0..10000000) {
                var resultInBetween: String = localOperation
                while (true) {
                    val localResult = performOperation(ops[randomSrc.nextInt(0,opsCount)], resultInBetween)
                    if (localResult.length > 4) {
                        break
                    } else {
                        resultInBetween = localResult
                        possibleNumbers.add(resultInBetween.toInt())
                    }
                }
            }
        }


        possibleNumbers.distinct().forEach { res += it }
  return res
*/
        return -1
    }


    fun performOperation(operation: String, number: String): String {
        var localRes = number
        when {
            operation.length == 1 -> { // [n]
//                println("performing [n] for $localRes and $operation")
                localRes = if (localRes == "0") operation else "$localRes$operation"
            }

            operation.contains('*') -> { // [*n]
//                println("performing * for $localRes and $operation")
                localRes = (localRes.toInt() * operation[1].digitToInt()).toString()
            }

            operation.contains('/') -> { // [/n]
//                println("performing / for $localRes and $operation")
                localRes = (localRes.toInt() / operation[1].digitToInt()).toString()
            }

            operation.contains('>') -> { //[n->m]
//                println("performing > for $localRes and $operation")
                localRes = localRes.replace(operation.first(), operation.last())
            }

            operation == "oct" -> { //[oct]
//                println("performing oct for $localRes and $operation")
                localRes = localRes.toInt().toString(8)
            }

            operation == "bksp" -> { //[bksp]
//                println("performing bksp for $localRes and $operation")
                localRes = localRes.dropLast(1)
                if (localRes.isEmpty()) localRes = "0"
            }
        }
//        println("got: $localRes")
        return localRes
    }
}