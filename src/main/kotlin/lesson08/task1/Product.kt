package org.example.lesson08.task1

interface Product {
    val name: String
    val basePrice: Double
    fun getFinalPrice(): Double
}