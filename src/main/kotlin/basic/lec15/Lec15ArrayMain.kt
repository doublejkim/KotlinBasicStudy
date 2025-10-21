package com.doublej.basic.lec15

fun main() {

    var arr = arrayOf(10, 20, 30)

    println("======================= 1)")
    for (i in arr.indices) {
        println("[${i}] : ${arr[i]}")
    }

    arr = arr.plus(40)
    println("======================= 2)")
    for ((idx, value) in arr.withIndex()) {
        println("[$idx] : $value")
    }


}