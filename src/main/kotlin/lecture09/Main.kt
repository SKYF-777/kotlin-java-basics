package org.example.lecture09


fun main() {
    val first = chooseHero(1)
    val second = chooseHero(2)
    var attacker = first
    var defender = second

    while (first.isAlive() && second.isAlive()) {
        val dise = (1..60).random()
        println("Кубик:$dise")
        attacker.attack(defender, dise)
        val temp = attacker
        attacker = defender
        defender = temp
        defender.attack(temp, dise)
    }//объявить победителя
}
fun chooseHero(player: Int): Hero{
    val name = "Игрок $player"
    println("$name, выберите класс:\n 1 - паладин\n 2 - разбойник\n 3 - лучник")
    return when (readln()) {
        "1" -> Paladin(name)
        "2" -> Rogue(name)
        "3" -> Archer(name)
        else -> Archer(name)
    }
}