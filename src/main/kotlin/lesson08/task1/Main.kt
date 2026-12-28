package org.example.lesson08.task1

fun main() {
    val cart: Array<Product> = arrayOf(
        Electronics("Смартфон", 3000.0),
        Clothing("Куртка", 500.0),
        Food("Хлеб", 3.0)
    )

    var fullSum = 0.0


    for (product in cart) {     // Выводим цены со скидками и считаем общую сумму
        val finalPrice = product.getFinalPrice()
        println("${product.name}: базовая цена = ${product.basePrice}, со скидкой = $finalPrice")
        fullSum += finalPrice
    }

    println("Общая сумма покупки: $fullSum")
}