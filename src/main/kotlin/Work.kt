package org.example

import org.example.lesson04.task1.reverseWords


//fun main (){
//    println("Enter num:")
//    var n = readln().toIntOrNull()?:0
//    var divider = 10
//    while(n/divider >= 10){
//        divider *= 10
//    }
//    while(n>9 && divider > 0){
//        n%=divider
//        divider /= 10
//    }
//
//}


fun main() {
    val array = intArrayOf(1, 3, 2, 5, 5, 4)
//    bubbleSort(array, true)
    println(sortDistinct(array).contentToString())
}

fun bubbleSort(array: IntArray) {
    for (i in 0 until array.size - 1) {
        var swapped = false
        for (j in 0 until array.size - 1 - i) {
            if (array[j] > array[j + 1]) {
                swap(array, i = j, j + 1)
                swapped = true
            }
        }
        println("Проход $i: ${array.contentToString()}")
        if (!swapped) break
    }
}

fun swap(array: IntArray, i: Int, j: Int) {
    val temp = array[i]
    array[i] = array[j]
    array[j] = temp
}

fun bubbleSort(array: IntArray, asc: Boolean) {
    if (asc) {
        bubbleSort(array)
    } else {
        for (i in 0 until array.size - 1) {
            var swapped = false
            for (j in 0 until array.size - 1 - i) {

                if (array[j] < array[j + 1]) {
                    swap(array, i = j, j + 1)
                    swapped = true
                }

            }
            println("Проход $i: ${array.contentToString()}")
            if (!swapped) break
        }
    }
}

fun sortDistinct(array: IntArray): IntArray {
    bubbleSort(array)
    var resultSize = 1
    for (i in 1 until array.size) {
        if (array[i] != array[i - 1]) {
            resultSize++
        }
    }

    val result = IntArray(resultSize)
    result[0] = array[0]
    var j = 1
    for (i in 1 until array.size) {
        if (array[i] != array[i - 1]) {
            result[j] = array[i]
            j++
        }
    }

    return result
}