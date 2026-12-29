package org.example.lesson08.task2

fun main(){
    val manager = Manager("Аня", 300.0)
    manager.rate = 5200.0

    val developer = Developer("Ваня", 250.0)
    developer.rate = 3500.0

    val intern = Intern("Олег")
    intern.rate = 1400.0

    val employees:Array<Employee> = arrayOf(manager, developer, intern)
    var allFond = 0.0

    for (employee in employees) {
        println(employee)
        allFond += employee.salary()
    }

    println("Общий зарплатный фонд: $allFond")
}