package org.example.lesson02.task2

fun main() {
    print("Введите баллы от 0 до 100: ")
    val score = readln().toInt()

    when (score) {
        in 90..100 -> println("Оценка A")
        in 75..89 -> println("Оценка B")
        in 50..74 -> println("Оценка C")
        in 30..49 -> println("Оценка D")
        in 0..29 -> println("Оценка F")
        else -> println("Некорректный ввод!")
    }
}