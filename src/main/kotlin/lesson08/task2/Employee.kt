package org.example.lesson08.task2

abstract class Employee(val name: String) {
    var rate:Double = 0.0
        set(value){
            if (value >= 0){field=value}
            else println("$name не может быть отрицательной ставки")
        }
    abstract fun salary():Double

    override fun toString(): String {
        return "${this::class.simpleName} $name: ставка = $rate, зарплата = ${salary()}" //выводились символ, спросил у гугла, сказал переопределить стринг для корректного отображения
    }

}