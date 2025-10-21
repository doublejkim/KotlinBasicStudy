package coroutine.lec03

import coroutine.lec01.printWithThread
import kotlinx.coroutines.*
import kotlin.system.measureTimeMillis

/**
 * 코루틴 빌더 종류
 *
 * 1) runBlocking
 * Blocking 된 코루틴을 실행
 *
 * 2) launch
 *  반환 값이 없는 코드를 실행
 *
 *
 * 3) async
 * 여러 api 를 동시에 호출하여 소요시간을 최소화 할 수 있음
 * 즉 여러개의 코루틴을 실행시켜놓고 모두 종료될때까지 기다린다음 결과를 한번에 가져오는 개념
 *
 */

fun main() {

    println("coroutineEx1 =====================================")
    coroutineEx1()

    println("coroutineEx2 =====================================")
    coroutineEx2()

    println("coroutineEx2 =====================================")
    coroutineEx3()

    println("coroutineEx4 =====================================")

    val startTime = System.currentTimeMillis();
    coroutineEx4()
    val endTime = System.currentTimeMillis();
    println("elapsed : ${endTime - startTime} ms")

    println("coroutineEx5 =====================================")

    coroutineEx5()

    println("coroutineEx6 =====================================")

    coroutineEx6()

    println("coroutineEx7 =====================================")

    coroutineEx7()
}

fun coroutineEx1() {

    runBlocking {

        printWithThread("Start")

        launch {
            delay(2_000L)
            printWithThread("Launch End")
        }
    }

    printWithThread("End") // End 가 출력되려면 약 2초동안 runBlocking 이 종료될때까지 실행되지 않음

}

fun coroutineEx2(): Unit = runBlocking {

    // lazy 옵션을 주면 명시적으로 start() 를 호출해야 시작이 됨
    // 또는 await() 으로 결과를 받으려고할때 시작됨
    val job = launch (start = CoroutineStart.LAZY) {
        printWithThread("Hello launch")
    }

    printWithThread("Before start...")
    delay(1_000L)
    job.start()

}

fun coroutineEx3(): Unit = runBlocking {

    val job = launch {

        (1..5).forEach {
            printWithThread(it)
            delay(500)
        }
    }

    delay(1_000)
    job.cancel()            // 실행되고 있는 코루틴 취소
}

fun coroutineEx4(): Unit = runBlocking {

    val job1 = launch {
        delay(1_000)
        printWithThread("Job 1")
    }
    job1.join()  // join 을 호출하면 첫번째 코루틴이 종료될때까지 기다렸다가 그다음 코루틴이 실행됨

    val job2 = launch { delay(1_000)
        printWithThread("Job 2") }

}

// async sample 1
fun coroutineEx5(): Unit = runBlocking {
    val job = async {
        3 + 5
    }

    val result = job.await()   // await() : async 에서의 결과를 가져옴

    printWithThread("result : ${result}")

}

// async sample 2
fun coroutineEx6(): Unit = runBlocking {

    val measureTimeMillis = measureTimeMillis {
        val job1 = async { apiCall1() }
        val job2 = async { apiCall2() }
        printWithThread(job1.await() + job2.await())
    }

    printWithThread("소요 시간 : $measureTimeMillis ms ") // 각 코투린별로 1초 딜레이가 존재함에도 불구하고 총 소요시간은 1.x 초임

}

suspend fun apiCall1(): Int {
    delay(1_000L)
    return 1
}

suspend fun apiCall2(): Int {
    delay(1_000L)
    return 2
}

// async sample 3
fun coroutineEx7(): Unit = runBlocking {

    val measureTimeMillis = measureTimeMillis {
        val job1 = async { apiCall3() }
        val job2 = async { apiCall4(job1.await()) }
        printWithThread(job2.await())
    }

    printWithThread("소요 시간 : $measureTimeMillis ms ")
}

suspend fun apiCall3(): Int {
    delay(1_000L)
    return 1
}

suspend fun apiCall4(num: Int): Int {
    delay(1_000L)
    return num + 2
}