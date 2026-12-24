package org.example.lesson07.task2

class Student(val name : String) {
    private val grades = mutableListOf<Int>()

    fun addGrade(grade: Int) {
        if(grade in 1..10){
            grades.add(grade)
        }else{
            println("Допустимы оценки от 1 до 10!")
        }
    }

    fun averageGrade(): Double{
        if (grades.isEmpty()) return 0.0
        var sum = 0
        for(grade in grades){
            sum += grade
        }
        return sum.toDouble() / grades.size
    }

    override fun toString(): String { //перопределяем для корректного отображения
        return "$name (Средний балл: ${"%.2f".format(averageGrade())})" //округляем до 2х знаков
    }
}