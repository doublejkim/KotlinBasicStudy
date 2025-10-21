package com.doublej.basic.lec09

class KotlinPerson (val name: String, var age: Int) {

    init {
        println("init called")
        if (age <= 0) {
            throw IllegalArgumentException("나이는 ${age} 일 수 없습니다.")
        }
    }

    constructor(name: String) : this(name, 1) {
        println("constructor(name: String) called")
    }

    constructor(): this("홍길동") {
        println("constructor() called")
    }

    fun isAdult1(): Boolean {
        return age >= 20
    }

    val isAdult2: Boolean
        get() = age >= 20

}

fun main() {
    var person1 = KotlinPerson("Kim", 20)
    println("name : ${person1.name}, age : ${person1.age}")

    person1.age = 30
    println("name : ${person1.name}, age : ${person1.age}")

    var person2 = KotlinPerson()
    println("name : ${person2.name}, age : ${person2.age}")

    println("isAdult1 : ${person2.isAdult1()}")
    println("isAdult2 : ${person2.isAdult2}")
}
