package org.example.lesson08.task1

class Electronics (
    override val name: String,
    override val basePrice: Double
) : Product {
    override fun getFinalPrice(): Double = basePrice * 0.90
}