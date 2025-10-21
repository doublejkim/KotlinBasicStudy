package com.doublej.basic.lec07



fun main() {

    println("parseIntOrThrow() : " + parseIntOrThrow("123"))
    //println("parsedInt : " + parseIntOrThrow("123x"))
    println("parseIntOrThrowV2() : " + parseIntOrThrowV2("456"))

    val filePrinterObj = FilePrinterSample()
    filePrinterObj.readFile()

}

fun parseIntOrThrow(str: String): Int {

    try {
        return str.toInt()
    } catch (e: NumberFormatException) {
        throw IllegalArgumentException("주어진 ${str} 은 숫자가 아닙니다 ")
    }
}

fun parseIntOrThrowV2(str: String): Int? {
    return try {
        str.toInt()
    } catch (e: NumberFormatException) {
        null
    }
}



