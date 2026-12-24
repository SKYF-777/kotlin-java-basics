package org.example.lecture09

class Armor(
    private val defence: Int,
    private var durability: Int,
) {
    fun block(damage: Int) : Int {
        if (durability <= 0) return damage
        durability--
        return maxOf(damage - defence, 0)
    }
}
