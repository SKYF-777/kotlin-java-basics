package org.example.lecture09

class Archer (name: String,
              weapon: Weapon = Weapon("Лук", 7),
              armor: Armor = Armor(2, 3)
) :
    Hero(name, 70, weapon, armor) {
    override val title = "Archer"
}