package org.example.lesson08.task2

class Manager(name:String,val bonus:Double): Employee(name) {
    override fun salary(): Double = rate + bonus
}