package org.example.lecture10

//fun main(){
//    println(safeDivide(5, 5))
//    println(safeDivide(1, 10))
//    val arr = intArrayOf(1, 2, 10)
//
//    println(safeGet(arr,0))
//    println(safeGet(arr,10))
//}
//
//fun safeDivide(a: Int, b: Int): Int? {//объявляем метод safeDivide с входными параметрами
//    return try {
//        a / b
//    }
//    catch(e:ArithmeticException){
//        null
//    }
//}
//
//fun safeGet(arr: IntArray,i :Int): Int?{
//    return try{
//        arr[i]
//    }
//    catch(e:ArrayIndexOutOfBoundsException){
//        null
//    }
//}
fun main() {
    val tests = arrayOf("2 + 3", "10 / 0", "7 ^ 2", "abc * 2", "1 +", "8 / 3")
    for (t in tests) {
        try {
            println("$t = ${calc(t)}")
        } catch (e: DivisionByZeroException) {
            println("Ноль! ${e.message}")
        } catch (e: CalcException) {
            println("Ошибка: ${e.message}")
        }
    }
}

fun calc(expr: String): Int {
    val parts = expr.trim().split(" ")
    if (parts.size != 3) throw BadFormatException("Нужно 'a op b', а пришло '$expr'")
    val a = parts[0].toIntOrNull() ?: throw BadFormatException("Не число в '$expr'")
    val b = parts[2].toIntOrNull() ?: throw BadFormatException("Не число в '$expr'")
    return when (parts[1]) {
        "+" -> a + b
        "-" -> a - b
        "*" -> a * b
        "/" -> if (b == 0) throw DivisionByZeroException() else a / b
        else -> throw UnknownOperatorException(parts[1])
    }
}