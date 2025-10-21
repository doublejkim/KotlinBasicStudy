package com.doublej.basic.lec10

class Penguine(
    speceis: String
) : Animal(speceis, 2), Swimmable, Flyable {

    private val wingCoung: Int = 2

    override fun move() {
        println("펭귄은 뒤뚱뒤뚱 걷는다")
    }

    override val legCount: Int
        get() = super.legCount + this.wingCoung

    override fun act() {
        super<Flyable>.act()
        super<Swimmable>.act()
    }
}