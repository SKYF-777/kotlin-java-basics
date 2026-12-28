package org.example.lesson08.task1

class Food (
    override val name: String,
    override val basePrice: Double
) : Product {
    // Без скидки оэтому без множителя
    override fun getFinalPrice(): Double = basePrice
}