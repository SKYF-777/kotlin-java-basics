package org.example

fun main() {
    println("")
    while (true) {
        println("Enter your number: ")
        val input = readln()
        if (input == "exit") break

        val number = input.toIntOrNull()
        if (number == null) {
            continue
        } else if (number % 2 == 0) {
            println("even")
        } else {
            println("odd")
        }
    }
}