package coroutine.lec04

import coroutine.lec01.printWithThread
import kotlinx.coroutines.*

/**
 * 코루틴의 취소
 *
 *
 * cancel() 를 사용하면되지만. 사용되고 있는 코루틴도 협조가 되어야함
 *
 * # 취소에 협조하는 방법 1
 *
 * delay() / yield() 같은 kotlinx.coroutines 패키지의 suspend 함수 사용
 *
 * # 취소에 협조하는 방법 2
 *
 * 코루틴 스스로 본인의 상태를 확인해 취소요청을 받았으면, CancellationException 던지기
 * isActive : 현재 코루틴이 활성화 되어있는지, 취소 신호를 받았는지
 *
 * Dispatchers.Default 로 현재 메인스레드와는 다른스레드에서 코루틴을 실행시키도록 하는 옵션
 *
 * # 고찰..
 *
 * delay() 같은 함수도 내부적으로는 CancellationException 을 throw 하여 종료시키고 있음
 * 즉, dela() 를 CancellationException 을 try ~ catch 로 잡아버리면 종료시키지 않을 수 있음
 *
 */

fun main() {

    println("ex1 =====================================")
    ex1()

    println("ex2 =====================================")
    ex2()

    println("ex3 =====================================")
    ex3()
}

fun ex1(): Unit = runBlocking {

    // delay() 로 대기중이었던 상태라서 cancel() 로 취소 가능
    val job1 = launch {
        delay(1_000L)
        printWithThread("Job1 End...")
    }

    val job2 = launch {
        delay(1_000L)
        printWithThread("Job2 End...")
    }

    delay(100L)
    job1.cancel()

}

fun ex2(): Unit = runBlocking {

    // delay() 로 협조되지 않아서 취소가 되지 않음.
    val job1 = launch {
        var i = 1
        var nextPrintTime = System.currentTimeMillis()
        while (i <= 3) {
            if (nextPrintTime <= System.currentTimeMillis()) {
                println("ex2) ${i++} 번째 호출")
                nextPrintTime += 1_000L
            }
        }
    }

    delay(100L)
    job1.cancel()

}


fun ex3(): Unit = runBlocking {

    // Default 옵션을 주면 , 해당 코루틴은 다른 스레드에서 실행이 됨
    // 즉 cancel() 를 호출이 되는 코루틴이 실행되는 스레드와는 다른 스레드에서 실행되게 보장해줘야 정상적으로 작동
    var i = 1
    val job1 = launch(Dispatchers.Default) {
        var nextPrintTime = System.currentTimeMillis()
        while (i <= 3) {
            if (nextPrintTime <= System.currentTimeMillis()) {
                println("ex2) ${i++} 번째 호출")
                nextPrintTime += 1_000L
            }

            if (!isActive) {
                throw CancellationException()
            }
        }
    }

    delay(100L)
    job1.cancel()

}



