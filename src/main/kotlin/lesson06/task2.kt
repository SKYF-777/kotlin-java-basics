package org.example.lesson06

fun main(){
    val n = readln().toInt()
    val a = IntArray(n)

    for (i in 0 until n){
        a[i] = readln().toInt()
    }
    // Создаём массив с клавиатуры

    val values = IntArray(n)
    val freq = IntArray(n)

    var num = 0 //ко-во различных чисел в value

    for (i in 0 until n){
        var index = -1
        for(j in 0 until num){
            if (values[j] == a[i]){
                index = j
                break
            }
        }
        if(index == -1){
            values[num] = a[i]
            freq[num] = 1
            num++
        }else{
            freq[index]++
        }
    }
    //Сортировка выбором
    for(i in 0 until num - 1){
        var min =i
        for(j in i + 1 until num){
            if (freq[j] > freq[min]||(freq[j] == freq[min] && values[j] < values[min])){
                min = j
            }
        }
        //меняем местами значения
        var temp = values[i]
        values[i] = values[min]
        values[min] = temp

        //меняем их частоты
        temp = freq[i]
        freq[i] = freq[min]
        freq[min] = temp
    }
    //выводим столько раз число , сколько должно быть
    for(i in 0 until num){
        for(j in 0 until freq[i]){
            print("${values[i]} ")
        }
    }
}