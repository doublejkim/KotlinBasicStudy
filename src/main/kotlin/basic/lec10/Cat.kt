package com.doublej.basic.lec10

class Cat (
    species: String
) : Animal(species, 4) {

    override fun move() {
        println("고양이는 사뿐사뿐 걷는다")
    }
}

