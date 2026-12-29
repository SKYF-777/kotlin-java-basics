package org.example.lesson08.task2

class Developer (name: String, val overtimePay: Double) : Employee(name){
    override fun salary(): Double = rate + overtimePay
}