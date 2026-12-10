package org.example.lesson5.task1

fun main(){
    val size = readln().toInt()
    val arr = IntArray(size){readln().toInt()} //В этой таске сделан ввод через Enter

    var num = 0
    var num2 = 0

    for(number in arr){
        if(number % 2 == 0){
            num2++
        }else{
            num++
        }
    }
    println("Ко-во нечётных значений: $num")
    println("Ко-во чётных значений: $num2")
}