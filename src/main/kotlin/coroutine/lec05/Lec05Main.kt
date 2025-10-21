package coroutine.lec05

import coroutine.lec01.printWithThread
import kotlinx.coroutines.*

/*
코루틴 취소 예외 정리

Case 1. 발생한 예외가 CancellationException 인 경우 "취소" 로 간주하고 부모 코루틴에게 전파 X

Case 2. 그 외 다른 예외가 발생한 경우 "실패" 로 간주하고 부모 코루틴에게 전파  O

다만 내부적으로는 취소나 실패 모두 "취소됨" 상태로 관리함
 */

fun main() {


   //lec05ex01()

    //lec05ex02()

    //lec05ex03()

    //lec05ex04()

    //lec05ex05()

    lec05ex06()

}

fun lec05ex01(): Unit = runBlocking {

    // launch : 코루틴을 만들건데.
    // CoroutineScope : 새로운 영역에서 만들것이고
    // Dispatchers.Default : 다른 스레드에서 실행시킴
    // 아래의 경우는 각각 3개의 루트 코루틴이 만들어짐 (runBlocking, launch, launch)
    val job1 = CoroutineScope(Dispatchers.Default).launch {
        delay(1_000L)
        printWithThread("Job 1")
    }

    val job2 = CoroutineScope(Dispatchers.Default).launch {
        delay(1_000L)
        printWithThread("Job 2")
    }

}

fun lec05ex02(): Unit = runBlocking {

    // launch 의 경우는 예외가 발생하면 예외를 기록하고 코루틴이 종료됨 ㄴ
    val job = CoroutineScope(Dispatchers.Default).launch {
        throw IllegalArgumentException()
    }

    delay(1_000L)

}

fun lec05ex03(): Unit = runBlocking {

    // 예외가 발생하지 않음
    // job.await() 을 사용해야지만 예외를 뱉게됨
    val job = CoroutineScope(Dispatchers.Default).async {
        throw IllegalArgumentException()
    }

    delay(1_000L)
    job.await()             // await() 이 되어야 예외 가능

}

fun lec05ex04(): Unit = runBlocking {

    // async 코루틴은 runBlocking 의 자식 코루틴 형태로 구성해놓는다면
    // await() 을 호출하지 않아도 예외를 확인 가능함
    // 자식 코루틴이 부모 코루틴으로 예외를 전파 했기 때문
    val job = async {
        throw IllegalArgumentException()
    }

    delay(1_000L)
}

fun lec05ex05(): Unit = runBlocking {

    // 자식 코루틴에서 발생한 예외를 부모 코루틴으로 전파하고 싶지 않다면? 가능
    // SupervisorJob() 사용
    val job = async(SupervisorJob()) {
        throw IllegalArgumentException()
    }

    delay(1_000L)
}

// 예외를 다루는 방법1
// try ~ catch 를 사용해서 코루틴 내부에서 catching 하는 방법
// try ~ catch 로 잡으면

// 예외를 다루는 방법2
// CoroutineExceptionHandler 사용 - 에러 발생 이후 에러 로깅  / 에러 메시지 전송 등에 활용

// CoroutineExceptionHandler 는 launch 에만 적용이 가능하고 부모 코루틴이 있으면 동작하지 않음

fun lec05ex06(): Unit = runBlocking {
    val exceptionHandler = CoroutineExceptionHandler { _, throwable ->
        printWithThread("예외")
        //throw throwable // 예외를 다시 throw 할 수 도 있음
    }

    // CoroutineExceptionHandler 를 사용하려면 별도의 스레드에서 동작해야함 (즉, 부모 코루틴이 있으면 안됨)
    val job = CoroutineScope(Dispatchers.Default).launch(exceptionHandler) {
        throw IllegalArgumentException()
    }

    delay(1_000L)
}

