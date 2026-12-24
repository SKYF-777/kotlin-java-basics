package org.example.lesson07.task1

class User (
    val login: String,
    val email: String,
    private var password: String,
) {
    fun checkPassword(input:String): Boolean {
        return password == input
    }

    fun changePassword(old: String, new:String): Boolean {
        if(checkPassword(old) && new.length >= 6) {
            password = new
            return true
        }
        return false
    }
    override fun toString(): String {
        return "User (login='$login', email='$email')"
    }
}