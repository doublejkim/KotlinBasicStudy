package com.doublej.basic.lec18

fun main() {


    val fruits = listOf<Fruit>(
        Fruit("apple", 1_000),
        Fruit("apple", 2_500),
        Fruit("banana", 1_500),
        Fruit("banana", 1_900),
        Fruit("banana", 2_500),
        Fruit("cherry", 3_500),
    )


    println("result 1) =============================================")

    val filterResult1 = fruits.filter { fruit -> fruit.name == "apple" }

    filterResult1.forEach{ println(it) }

    println("result 2) =============================================")

    val filterResult2 = fruits.filter { fruit -> fruit.name == "apple" }
        .map { fruit -> fruit.price } // mapNotNull 도 유용


    filterResult2.forEach{ println(it) }

    println("result 3) =============================================")

    val allResult = fruits.all { fruit -> fruit.name == "apple" }

    println("allResult : $allResult")

    val noneResult = fruits.none { fruit -> fruit.price > 10_000 }

    println("noneResult : $noneResult")

    val anyResult = fruits.any { fruit -> fruit.price >= 1_000 }

    println("anyResult : $anyResult")

    val count = fruits.count()

    println("count : $count")

    println("result 4) =============================================")

    val sortedByResult = fruits.sortedBy { fruit -> fruit.price } // Descending 도 가능

    sortedByResult.forEach { println(it) }


    println("result 5) =============================================")

    val distinctResult = fruits.distinctBy { fruit -> fruit.name }
        .map { fruit -> fruit.name }

    distinctResult.forEach { println(it) }

    println("result 6) =============================================")

    val firstFruit = fruits.first()  // firstOrNull() 로  첫번째 값 또는 null 을 획득도 가능 . first() 는 null 이 아니어야함
    println(firstFruit)

    val lastFruit = fruits.last()
    println(lastFruit)

    println("result 7) ============================================= @@@ : groupBy")

    val groupedFruitsMap = fruits.groupBy { fruit -> fruit.name } // filter 도 덧붙일 수 있음

    for ((key, value) in groupedFruitsMap.entries) {

    }


}

data class Fruit(
    val name: String,
    val price: Int
)