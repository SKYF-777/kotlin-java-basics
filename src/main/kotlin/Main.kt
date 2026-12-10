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

fun main() {
    print("Введите текст: ")
    val input = readln()?: ""

    val result = reverseWords(input)
    println("Получаем:$result")
}