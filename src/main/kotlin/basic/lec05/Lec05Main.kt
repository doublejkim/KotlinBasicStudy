package com.doublej.basic.lec05

fun main(args: Array<String>) {


    //validateScoreIsNotNegative(-1)

    println(getPassOrFail(70))
    println(getGrade(81))
    println(getGradeWithSwtich(100))
}

fun validateScoreIsNotNegative(score: Int) {
    println("======= validateScoreIsNotNegative()")
    if (score !in 0..100) {
        throw IllegalArgumentException("${score}  는 0보다 작을 수 없습니다.")
    }
}

fun getPassOrFail(score: Int): String {
    println("======= getPassOrFail()")
    return if(score >= 50) {
        "P"
    } else {
        "F"
    }
}

fun getGrade(score: Int): String {
    println("======= getGrade()")
    return if (score >= 90) {
        "A"
    } else if (score >= 80) {
        "B"
    } else if (score >= 70) {
        "C"
    } else {
        "D"
    }

}

fun getGradeWithSwtich(score: Int): String {
    println("======= getGradeWithSwtich()")
    // switch ~ case
    return when (score / 10) {
        10, 9 -> "A"
        8 -> "B"
        7 -> "C"
        else -> "D"
    }

}