package org.example.lesson06

fun moveNum(array: IntArray){
    for (i in 1 until array.size){
        val current = array[i]
        if (current >= 0)continue //Пропускаем и оставляем на местах 0 и выше, после сдвигаем все неотрицательные перед current вправо
        var j = i -1
        while (j >= 0 && array[j] >=0){
            array[j + 1] = array[j]
            j--
        }
        // вставляем на свободное место отрицательное число
        array[j + 1] = current
    }

}

fun main(){
    val num = intArrayOf(4, -3, 2, -1, 0, -5)
    println("Последовательность ДО: ${num.joinToString()}")
    moveNum(num)
    println("Последовательность после: ${num.joinToString()}")
}