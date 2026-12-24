package org.example.lecture09

class Rogue(
    name: String,
    weapon: Weapon = Weapon("Кинжал", 5),
    armor: Armor = Armor(4, 5)
) :
    Hero(name, 90, weapon, armor) {
    override val title = "Rogue"
}