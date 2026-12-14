package org.example

import org.example.lesson04.task1.reverseWords

//fun main() {
//    println("Введите строку: ")
//    val s = readln()
//    if(s.contains(" ")){
//        println("Строка содержит пробел! ${s.indexOf(" ")}")
//
//    }else{
//        println("Не содержит пробел!")
//    }
//}

//fun main() {
//    val s = buildString {
//        append("Java")
//        append(" ")
//        append("is")
//        append(" ")
//        append("fun")
//    }
//    println(s)
//    val c = s.replace("Java","kotlin")
//
//    println(c)
//    println(c.uppercase())
//}

//fun main() {
//   val input = readln()
//    for(c in input){
//        print("${c.code}  ")
//    }
//}

//fun main() {
//    val array = intArrayOf(0, 2, 3 , 4, 6)
//    bubbleSort(array)
//}
//
//fun bubbleSort(array:IntArray) {
//    for(i in 0 until array.size -1){
//        var swapped = false
//        for(j in 0 until array.size -1 -i) {
//            if (array[j] > array[j + 1]) {
//                swap(array, j, j + 1)
//                swapped = true
//            }
//        }
//        println("Проход $i: ${array.contentToString()}")
//        if(!swapped) break
//    }
//}
//
//fun swap(array:IntArray, i:Int, j:Int) {
//    val temp = array[i]
//    array[i] = array[j]
//    array[j] = temp
//}