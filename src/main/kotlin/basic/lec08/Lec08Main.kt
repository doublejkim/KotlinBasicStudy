package com.doublej.basic.lec08

fun main() {


    println("max(1, 3) :" + max(1, 3))
    println("max2(1, 3) :" + max(1, 3))

    println("========== repeatDefaultParam(\"Hello\")")
    repeatDefaultParam("Hello")

    println("========== repeatDefaultParam(\"Hello\", false)")
    repeatDefaultParam("Hello", useNewLine = false)

    println("\n========== funcVarArg(\"aaa\",\"bbb\",\"ccc\")")
    printVarArg("aaa", "bbb", "ccc")

    println("\n========== funcVarArg(*arr1")
    val arr1 = arrayOf("ddd", "eee", "fff")
    printVarArg(*arr1)




}

fun max(a: Int, b: Int): Int {
    return if (a > b) {
        a
    } else {
        b
    }
}

fun max2(a: Int, b: Int) = if (a > b)  a  else  b


fun repeatDefaultParam(str: String, num: Int = 3, useNewLine: Boolean = true) {
    for (i in 1..num) {

        if (useNewLine) {
            println(str)
        } else {
            print(str)
        }

    }
}

fun printVarArg(vararg strings: String) {
    for (str in strings) {
        println(str)
    }
}

