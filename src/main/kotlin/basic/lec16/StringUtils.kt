package com.doublej.basic.lec16

fun main() {

    val str = "abcdef"

    println(str.lastChar())

}

fun String.lastChar(): Char { // 확장 함수
    return this[this.length - 1]
}