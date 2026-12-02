package dz

import kotlinx.coroutines.*

fun main() = runBlocking {
    val firstTimer = launch {
        for (number in 1..5) {
            delay(500)
            println("Первый таймер: $number")
        }
    }

    val secondTimer = launch {
        for (number in 10..15) {
            delay(300)
            println("Второй таймер: $number")
        }
    }

    val thirdTimer = launch {
        for (number in 100..105) {
            delay(700)
            println("Третий таймер: $number")
        }
    }

    joinAll(firstTimer, secondTimer, thirdTimer)
    println("Все таймеры завершены")
}