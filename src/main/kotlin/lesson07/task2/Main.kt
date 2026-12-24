package org.example.lesson07.task2

fun main() {
    val student1 = Student("Mikle")
    student1.addGrade(8)
    student1.addGrade(5)
    student1.addGrade(10)

    val student2 = Student("Nik")
    student2.addGrade(8)
    student2.addGrade(9)

    val student3 = Student("Dine")
    student3.addGrade(7)
    student3.addGrade(9)
    student3.addGrade(10)

    val group = Group(arrayOf(student1, student2, student3))

    val bestStudent = group.best()
    println("Лучший:$bestStudent")
}