package com.doublej.basic.lec12

fun main() {

    val newBaby = Person.newBaby("김갑환")

    println("name : ${newBaby.name}")
    println("age : ${newBaby.age}")

}


class Person private constructor(
    var name: String,
    var age: Int,
){
    companion object { // 이름 붙일수도있고 인터페이스를 구현할수도 있음 . companion object Factory 등과 같이...
        private const val MIN_AGE = 1  // val 만 사용하면 runtime 시에 할당, const 를 붙히면 compile 시에 시에 할당
        fun newBaby(name: String): Person {
            return Person(name, MIN_AGE)
        }
    }

}


object Singleton { // obejct 키워드를 사용하면 싱글톤 객체 만들 수 있음
    var a: Int = 0
}