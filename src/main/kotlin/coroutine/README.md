
## 2.6. Structured Concurrency

![img.png](../../../../img/coroutine_lifecycle.png)

- 자식 코루틴에서 예외가 발생할 경우, Structured Concurrency 에 의해 부모 코루틴이 취소되고, 부모 코루틴의 다른 자식 코루틴들도 취소 됨 
- 자식 코루틴에서 예외가 발생하지 않더라도 부모 코루틴이 취소되면, 자식 코루틴들이 취소 됨
- 단, CancellationException 은 정상적인 취소로 간주하기 때문에 부모 코루틴에게 전파되지 않고, 부모 코루틴의 다른 자식 코루틴을 취소시키지도 않음 

## 2.7. CoroutineScope 과  CoroutineContext

```kotlin
fun main(): Unit = runBlocking {
    val job1 = CoroutineScope(Dispatchers.Default).launch {
        delay(1_000L)
        printWithTrhead("Job w")
    }
}
```

- launch, async 는 CoroutineScope 의 확장함수 이다
- CoroutineScope : 코루틴이 탄생할 수 있는 영역. 주요 역할은 CoroutineContext 라는 데이터를 보관하는 것
- CoroutineContext : 코루틴과 관련된 데이터를 보관
- Dispatcher : 코루틴이 어떤 스레드에 배정될지를 관리하는 역할 

![img.png](../../../../img/coroutinescope.png)

- CoroutineScope 에서 Context 를 가져와 설정할때 부모 자식 관계도 설정 함 

### 2.7.1. CoroutineContext

- Map, Set 을 합쳐놓은 형태 

### 2.7.2. CoroutineDispatcher

- 코루틴을 스레드에 배정하는 역할

1. Dispatchers.Default : 가장 기본적인 디스패처, CPU 자원을 많이 쓸 때 권장. 별다른 설정이 없으면 이 설정 사용
2. Dispatchers.IO : IO 작업에 최적화 되어있음
3. Dispatchers.Main : 보통 UI 컴포넌트를 조작하기 위한 디스패처. 특정 의존성(ex : Android)을 갖고 있어야 정상적으로 활용할 수 있음 

### 2.7.3. ExecutorService 를 디스패처로 변경가능 

- asCoroutineDispatcher() 확장 함수 사용 

```kotlin
import java.util.concurrent.Executors

val threadPool = Executors.newSingleThreadExecutor()
CoroutineScope(threadPool.asCoroutineDispatcher()).launch {
    println("새로운 코루틴")
}

```

## 2.8. suspending function

- 또다른 suspend function 을 호출 가능 
- 코루틴이 중지 되었다가 재개 될 수 있는 지점 (suspending point)
- 여러 비동기 라이브러리를 사용할 수 있게 도와줌 
- coroutineScope : 추가적인 코루틴을 만들고, 주어진 함수 블록이 바로 실행. 만들어진 코루틴이 모두 오나료되면 다음 코드로 넘어감
- withContext : coroutineScope  과 기본적으로 유사. context 에 변화를 주는 기능이 추가적으로 있음 
- withTimeout / withTimeoutOrNull : coroutineScope 과 기본적으로 유사. 주어진 시간안에 새로 생긴 코루틴이 완료되어야함. 주어진 시간에 완료되지 않으면, 예외를던지거나  null 이 반환됨

## 2.9. 코루틴과 Continuation

