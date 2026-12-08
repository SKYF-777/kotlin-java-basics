package org.example.lesson04.task1

fun  reverseWords(input: String): String {
    val result = StringBuilder() //В созданный пустой StringBuilder будет записываться результат
    var start = 0 //Начало слова
    val inputTrim = input.trim()//Убираем пробелы по краям если они есть

    while (start < inputTrim.length) {
        var end = inputTrim.indexOf(' ', start)//Ищет первый пробел

        if (end == -1) { //Если -1 пробелов не найдено. значит последнее слово
            end = inputTrim.length
        }

        val word = inputTrim.substring(start, end)//извлекаем слово от первого индекса до пробела

        if (result.isNotEmpty()){
            result.insert(0, " ")//Если в result уже что-то есть добавляем пробел перед ним.
        }
        result.insert(0, word) // добавляем слово на первую позицию
        start = end + 1 //Перешли на слово после пробела
    }
return result.toString() // Возвращаем обычную строку

}