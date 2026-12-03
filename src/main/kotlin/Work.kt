package org.example


fun main (){
    println("Enter num:")
    var n = readln().toIntOrNull()?:0
    var divider = 10
    while(n/divider >= 10){
        divider *= 10
    }
    while(n>9 && divider > 0){
        n%=divider
        divider /= 10
    }

}