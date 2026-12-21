package org.example.lesson07.task1

fun main (){
    val user = User("Mikhail7788", "Mikhail@gmail.com", "1234@4321")

    println(user)

    println(user.checkPassword("Mikhail7788"))//ошибочно ввожу логин вместо пороля
    println(user.checkPassword("1234@4321"))//ввожу правильтный

    println(user.changePassword("1234@4321", "123@3"))// меньше шести значений
    println(user.changePassword("1234@4321", "56565656"))//успешно поменял

    println(user.checkPassword("56565656"))
}