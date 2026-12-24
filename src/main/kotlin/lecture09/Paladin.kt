package org.example.lecture09

class Paladin(name: String,
              weapon: Weapon = Weapon("Молот", 3),
              armor: Armor = Armor(6, 8)
) :
    Hero(name, 120, weapon, armor) {
    override val title = "Paladin"
}