package org.example.lecture10

fun parseAge(age: String): Int? {

    val ageInt = age.toIntOrNull() ?: throw IllegalArgumentException("Возраст $age не является числом")

    require(ageInt in 0..150) {
        "возраст вне диапазона"
    }
    return ageInt;
}

fun main(){
    val runProgram = arrayOf("25","abc","-3", "168")
    var ok = 0
    var bad = 0
    for(age in runProgram){
        try {
            println("parseAge is ${parseAge(age)}")
            ok++
        }catch (e:Exception){
            println(e.message)
            bad++
        }
    }
    println("failure rate $bad")
    println("failure rate $ok")
}