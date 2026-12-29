package org.example.lesson08.task2

class Intern(name: String) : Employee(name) {
    override fun salary(): Double = rate
}