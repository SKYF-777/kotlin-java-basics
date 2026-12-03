package org.example.lesson02.task3

fun main() {
    print("Число N: ")
    val n = readln().toInt()

    for (i in 1..10) {
        println("$n * $i = ${n * i}")
    }
}