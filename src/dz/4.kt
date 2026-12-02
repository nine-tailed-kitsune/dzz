package dz

import kotlinx.coroutines.*

suspend fun getPrice(): Double {
    delay(2000)
    return 1000.0
}

suspend fun getDiscount(): Int {
    delay(3000)
    return 15
}

suspend fun getDeliveryPrice(): Double {
    delay(1000)
    return 300.0
}

fun main() = runBlocking {
    val price = async { getPrice() }
    val discount = async { getDiscount() }
    val deliveryPrice = async { getDeliveryPrice() }
    val priceWithDiscount = price.await() * (100 - discount.await()) / 100
    val totalPrice = priceWithDiscount + deliveryPrice.await()

    println("Цена товара: ${price.await()}")
    println("Скидка: ${discount.await()}%")
    println("Доставка: ${deliveryPrice.await()}")
    println("Итоговая стоимость: $totalPrice")
}