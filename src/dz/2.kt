package dz

import kotlinx.coroutines.*
import kotlin.system.measureTimeMillis

suspend fun loadProducts() {
    delay(3000)
    println("Товары загружены")
}

suspend fun loadUsers() {
    delay(2000)
    println("Пользователи загружены")
}

suspend fun loadSettings() {
    delay(1000)
    println("Настройки загружены")
}

fun main() = runBlocking {
    val sequentialTime = measureTimeMillis {
        loadProducts()
        loadUsers()
        loadSettings()
    }
    println("Последовательная загрузка: $sequentialTime мс")

    val concurrentTime = measureTimeMillis {
        coroutineScope {
            launch { loadProducts() }
            launch { loadUsers() }
            launch { loadSettings() }
        }
    }
    println("Конкурентная загрузка: $concurrentTime мс")
}