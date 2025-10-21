package com.doublej.basic.lec05

fun main() {

    loop1()
    loop2()
    loop3()
    loop4()
    loop5()
}

fun loop1() {
    println("=========== loop1")

    val numbers = listOf(1L, 2L, 3L)
    for (number in numbers) {
        println(number)
    }

    println()
}

fun loop2() {
    println("=========== loop2")

    for (i in 1..3) {
        println(i)
    }

    println()
}

fun loop3() {
    println("=========== loop3")
    for (i in 10 downTo 1) {
        println(i)
    }
    println()
}

fun loop4() {
    println("=========== loop4")

    for (i in 1..5 step 2) {
        println(i)
    }

    println()
}

fun loop5() {
    println("=========== loop5")

    var i = 1
    while (i <= 3) {
        println(i)
        i++
    }

    println()
}