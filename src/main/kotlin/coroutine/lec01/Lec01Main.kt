package coroutine.lec01

import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.yield

/*
VM Opeiton 에 -Dkotlinx.coroutines.debug 을 설정하면 코루틴넘버링 된 값도 볼 수 있음
 */

fun main(): Unit = runBlocking {

    printWithThread("START")

    launch { // launch : 반환값이 없는 코루틴을 만듦
        newRoutine()
    }
    yield()
    printWithThread("END")

}

suspend fun newRoutine() {
    val num1 = 1
    val num2 = 2
    yield()                     // yield() : 지금 코루틴을 중단하고 다른 코루틴이 실행되도록 함  (스레드를 양보)
    printWithThread("${num1 + num2}")
}

fun printWithThread(str: Any) {
    println("[${Thread.currentThread().name}] $str")
}