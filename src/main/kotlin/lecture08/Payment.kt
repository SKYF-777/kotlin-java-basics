package org.example.lecture08

abstract class Payment(val amount:Int,val currency :String) {
    abstract fun processPayment()
}
class PayPalPayment(amount:Int,currency:String, private val email:String):Payment(amount,currency){
    override fun processPayment() {
        println("$amount payment is $currency and $email")
    }
}

class CreditCardPayment(amount:Int,currency:String, private val cardNumber:String):Payment(amount,currency){
    override fun processPayment() {
        println ("creditCardPayment $amount and $currency and ${cardNumber.takeLast(4)}")
    }
}
