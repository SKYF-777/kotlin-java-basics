package lesson02.task1


fun main() {
    print("Длину прямоугольника: ")
    val length = readln().toDoubleOrNull()

    print("Ширина прямоугольника: ")
    val width = readln().toDoubleOrNull()

    if (length == null || width == null) {
        println("Введено не число!")
    } else if(length <= 0 || width <= 0){
        println("Отрицательные числа!")
    }else{
        val perimeter = 2 * (length + width)
        val area = length * width
        println("Периметр прямоугольника = $perimeter")
        println("Площадь прямоугольника = $area")
    }
}