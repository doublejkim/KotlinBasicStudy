package advanced.ch01


fun main() {

    ch02GenericFun2()

}

fun ch01GenericFun1() {

    println("제네릭 타입파라미터 예제 1")

    val cage = Cage()
    cage.put(Dog("시츄"))

    //val dog: Dog = cage.getFirst() as Dog // cage 에 Cat 객체가 들어가있다면 에러 발생

    val cat: Cat = cage.getFirst() as? Cat
        ?: throw IllegalArgumentException()

}

fun ch02GenericFun2() {

    println("제네릭 타입파라미터 예제 2")

    val cage = Cage2<Cat>()
    cage.put(Cat("러시안블루"))

    val cat: Cat = cage.getFirst()
    println("cat : ${cat.name}")
}

class Cage {

    private val animals: MutableList<Animal> = mutableListOf()

    fun getFirst(): Animal {
        return animals.first();
    }

    fun put(animal: Animal) {
        this.animals.add(animal)
    }

    fun moveFrom(cage: Cage) {
        this.animals.addAll(cage.animals)
    }

}

class Cage2<T> {
    private val animals: MutableList<T> = mutableListOf()

    fun getFirst(): T {
        return animals.first();
    }

    fun put(animal: T) {
        this.animals.add(animal)
    }

    fun moveFrom(cage: Cage2<T>) {
        this.animals.addAll(cage.animals)
    }
}

abstract class Animal (
    val name: String,
)

abstract class Mammal(name: String) : Animal(name)

class Dog(name: String) : Mammal(name)

class Cat(name: String) : Mammal(name)