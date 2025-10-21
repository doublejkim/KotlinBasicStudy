package com.doublej.basic.lec17

fun main() {

    val fruits = listOf(
        Fruit("apple", 1_000),
        Fruit("apple", 3_200),
        Fruit("apple", 2_100),
        Fruit("banana", 3_400),
        Fruit("banana", 8_900)
    )

    //println(fruits[0])

    val isApple1 = fun(fruit: Fruit): Boolean {
        return fruit.name == "apple" && fruit.price < 3_000
    }

    val isApple2 = { fruit: Fruit -> fruit.name == "apple" && fruit.price < 3_000 }

    val filterFruits = filterFruits(fruits, isApple2)

    filterFruits.forEach{println(it)}

    val filterFruits2 = filterFruits(fruits) { it.name == "banana"}

    filterFruits2.forEach{println(it)}
}

fun filterFruits(fruits: List<Fruit>, filter: (Fruit) -> Boolean): List<Fruit> {
    val results = mutableListOf<Fruit>()
    for (fruit in fruits) {
        if (filter(fruit)) {
            results.add(fruit)
        }
    }
    return results
}

data class Fruit(val name:String, val price:Int) {

}