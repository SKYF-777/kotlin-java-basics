package org.example.lesson5.task1

fun main(){
    val n = readln().toInt()
    val arr = readln().split(" ").map { it.toInt() }

    var minNum = arr[0]
    var maxNum = arr[0]

    var minIndex = arr[0]
    var maxIndex = arr[0]

    for(i in 0 until n){
        if(arr[i] < minNum){
            minNum = arr[i]
            minIndex = i
        }
        if(arr[i] > maxNum){
            maxNum = arr[i]
            maxIndex = i
        }
    }
    println("Максимальное число: ${maxNum}")
    println("Минимальное число: ${minNum}")
    println("Индекс минимального числа: ${minIndex}")
    println("Индекс максимального числа: ${maxIndex}")

}