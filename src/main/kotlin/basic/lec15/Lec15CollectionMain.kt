package com.doublej.basic.lec15

fun main() {

    val numbers = listOf(10, 20)
    //val emptyList = emptyList<Int>()

    println("======================= 1) List example")
    for (num in numbers) {
        println(num)
    }

    println("======================= 2) List example")
    for ((index, value) in numbers.withIndex()) {
        println("[$index] : $value")
    }

    numbers.forEach{i -> println(i)}

    println()
    println("======================= 3) Set example")

    val numberSet = setOf(100, 200)

    for (num in numberSet) {
        println(num)
    }

    println("======================= 4) Set example")

    for ((index, value) in numberSet.withIndex()) {
        println("[$index] : $value")
    }


    println()
    println("======================= 5) Map example")

    val oldMap = mutableMapOf<Int, String>()
    oldMap[1] = "Monday" // oldMap.put
    oldMap[2] = "Tuesday"

    val map2 = mapOf(1 to "Monday", 2 to "Tuesday") // immutable map

    for (key in oldMap.keys) {
        println(oldMap[key])
    }

    println("======================= 6) Map example")

    for ((key, value) in oldMap.entries) {
        println("$key : $value")
    }




}
