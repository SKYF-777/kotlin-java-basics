package org.example.lecture08

abstract class Transport(val name:String, val speed:Double) {
    abstract fun move()
    open fun info(){
        println("Moving $name to $speed")
    }
}

class Car(name:String, speed:Double):Transport(name,speed){
    override fun move() {
        println("$name moving forward.")
    }
    override fun info(){
        println("$name this car.")
    }
}
class Bicycle(name:String, speed:Double):Transport(name,speed){
    override fun move() {
        println("$name moving near the road.")
    }
}
class Plane(name:String, speed:Double):Transport(name,speed){
    override fun move() {
        println("$name flies.")
    }
}
