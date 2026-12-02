package dz

import kotlinx.coroutines.*

fun main() = runBlocking {

    var progress = 0

    val download = launch {
        for (percent in 0..100 step 5) {
            progress = percent
            println("Загружено: $progress%")
            delay(200)
        }
    }

    delay(2000)
    download.cancelAndJoin()

    println("Последний процент: $progress%")
    println("Загрузка отменена")
}