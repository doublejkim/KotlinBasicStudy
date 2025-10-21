package com.doublej.basic.lec14


fun main() {
    val person1 = PersonDto("Jack", 20)
    println(person1)
}

data class PersonDto(
    val name: String,
    val age: Int,
) {
}