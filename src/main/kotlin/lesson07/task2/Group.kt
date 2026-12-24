package org.example.lesson07.task2

class Group(private val students: Array<Student>) {
    fun best(): Student? {
        if (students.isEmpty()) return null

        var bestStudent = students[0]//первый студент для сравнения
        for (student in students) {
            if (student.averageGrade() > bestStudent.averageGrade()) {
                bestStudent = student
            }
        }
        return bestStudent
    }
}