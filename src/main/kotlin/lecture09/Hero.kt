package org.example.lecture09

abstract class Hero(
    val name: String,
    private var health: Int,
    var weapon: Weapon,
    private val armor: Armor,
) {
    abstract val title: String

    fun isAlive() = health > 0

    fun info(){
        println("$title $name\n Здоровье: $health\n Оружие: ${weapon.name}, ${weapon.attack}")
    }

    private fun takeDamage(damage: Int) : Int{
        val taken = armor.block(damage)
        health = maxOf(health - taken, 0)
        return taken
    }

    fun attack(enemy: Hero, dice: Int){
        val damage = weapon.attack * dice
        val taken = enemy.takeDamage(damage)//сколько урона получил соперник
        println("$title $name бьет на $damage, прошло $taken. У ${enemy.name} осталось ${enemy.health}")
    }

}


