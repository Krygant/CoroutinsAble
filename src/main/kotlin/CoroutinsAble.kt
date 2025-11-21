import kotlinx.coroutines.*
import kotlin.coroutines.EmptyCoroutineContext


///*
//Вопросы: Cancellation
//Вопрос №1
//Отработает ли в этом коде строка <--? Поясните, почему да или нет.
// */
//fun main() = runBlocking {
//    val job = CoroutineScope(EmptyCoroutineContext).launch {
//        launch {
//            delay(500)
//            println("ok") // <-- Строка не отработает, потому что
//            // родительская корутина получит команду отмены раньше,
//            // чем завершатся внутренние задержки обеих дочерних корутин.
//        }
//        launch {
//            delay(500)
//            println("ok")
//        }
//    }
//    delay(100)
//    job.cancelAndJoin()
//}

///*
//Вопросы: Cancellation
//Вопрос №2
//Отработает ли в этом коде строка <--? Поясните, почему да или нет.
// */
//fun main() = runBlocking {
//    val job = CoroutineScope(EmptyCoroutineContext).launch {
//        val child = launch {
//            delay(500)
//            println("ok") // <--Не отработает. Корутина child отменяется, и её выполнение
//            // прекращается ещё до задержки в 500 мс.
//        }
//        launch {
//            delay(500)
//            println("ok") // вторая корутина продолжает выполняться самостоятельно
//            // и не зависит от состояния первой корутины и успешно выводит сообщение "ok"
//        }
//        delay(100)
//        child.cancel()
//    }
//    delay(100)
//    job.join()
//}

///*
//Вопросы: Exception Handling
//Вопрос №1
//Отработает ли в этом коде строка <--. Поясните, почему да или нет.
// */
//fun main() {
//    with(CoroutineScope(EmptyCoroutineContext)) {
//        try {
//            launch {
//                throw Exception("something bad happened")
//            }
//        } catch (e: Exception) {
//            e.printStackTrace() // <-- Строка не отработает, поскольку исключение будет
//            // обработано диспетчером корутин, а не внешним блоком try-catch
//        }
//    }
//    Thread.sleep(1000)
//}

///*
//Вопросы: Exception Handling
//Вопрос №2
//Отработает ли в этом коде строка <--. Поясните, почему да или нет.
// */
//fun main() {
//    CoroutineScope(EmptyCoroutineContext).launch {
//        try {
//            coroutineScope {
//                throw Exception("something bad happened")
//            }
//        } catch (e: Exception) {
//            e.printStackTrace() // <-- Отработает, благодаря механизму распространения
//            // исключений в корутинах, исключение перехватится внешним обработчиком
//            // и выведет сообщение об ошибке.
//        }
//    }
//    Thread.sleep(1000)
//}

///*
//Вопросы: Exception Handling
//Вопрос №3
//Отработает ли в этом коде строка <--. Поясните, почему да или нет.
// */
//fun main() {
//    CoroutineScope(EmptyCoroutineContext).launch {
//        try {
//            supervisorScope {
//                throw Exception("something bad happened")
//            }
//        } catch (e: Exception) {
//            e.printStackTrace() // <-- Отработает. Исключение перехватывается внешним
//            // обработчиком исключений, следовательно, printStackTrace() будет вызван
//        }
//    }
//    Thread.sleep(1000)
//}

///*
//Вопросы: Exception Handling
//Вопрос №4
//Отработает ли в этом коде строка <--. Поясните, почему да или нет.
// */
//fun main() {
//    CoroutineScope(EmptyCoroutineContext).launch {
//        try {
//            coroutineScope {
//                launch {
//                    delay(500)
//                    throw Exception("something bad happened") // <--Строка не отработает, потому что
//                    // вторая корутина досрочно завершит работу всей внутренней области корутин
//                    // до завершения первой корутины.
//                }
//                launch {
//                    throw Exception("something bad happened")
//                }
//            }
//        } catch (e: Exception) {
//            e.printStackTrace()
//        }
//    }
//    Thread.sleep(1000)
//}

///*
//Вопросы: Exception Handling
//Вопрос №5
//Отработает ли в этом коде строка <--. Поясните, почему да или нет.
// */
//fun main() {
//    CoroutineScope(EmptyCoroutineContext).launch {
//        try {
//            supervisorScope {
//                launch {
//                    delay(500)
//                    throw Exception("something bad happened1") // <-- Эта строка отработает,
//                    // поскольку обе корутины завершаются независимо друг от друга даже несмотря
//                    // на обработку первого исключения.
//                }
//                launch {
//                    throw Exception("something bad happened2")
//                }
//            }
//        } catch (e: Exception) {
//            e.printStackTrace() // <--Строка отработает. Когда первая корутина заканчивает ожидание
//            // и пытается бросить своё исключение, оно обрабатывается отдельно от второго
//            // исключения. Поэтому мы видим два отдельных трассировки стека в выводе ошибок.
//        }
//    }
//    Thread.sleep(1000)
//}

///*
//Вопросы: Exception Handling
//Вопрос №6
//Отработает ли в этом коде строка <--. Поясните, почему да или нет.
// */
//fun main() {
//    CoroutineScope(EmptyCoroutineContext).launch {      //первая корутина
//        CoroutineScope(EmptyCoroutineContext).launch {  //вторая корутина
//            launch {                                    //третья корутина
//                delay(1000)
//                println("ok") // <--Строка не будет выполнена. Причина
//                // заключается в том, что исключение, возникающее во второй корутине,
//                // отменяет всю иерархию дочерних корутин, включая третью корутину,
//                // ответственную за вывод строки "ok".
//            }
//            launch {                                    //четвертая корутина
//                delay(500)
//                println("ok")
//            }
//            throw Exception("something bad happened")
//        }
//    }
//    Thread.sleep(1000)
//}

/*
Вопросы: Exception Handling
Вопрос №7
Отработает ли в этом коде строка <--. Поясните, почему да или нет.
 */
fun main() {
    CoroutineScope(EmptyCoroutineContext).launch {
        CoroutineScope(EmptyCoroutineContext + SupervisorJob()).launch {
            launch {
                delay(1000)
                println("ok") // <--Строка не отработает и будет выброшено исключение "something bad happened".
                // Поскольку обработка исключений отсутствует, исключение выходит наружу и прерывает выполнение
                // корутины, вызывая ошибку.
            }
            launch {
                delay(500)
                println("ok")
            }
            throw Exception("something bad happened")
        }
    }
    Thread.sleep(1000)
}