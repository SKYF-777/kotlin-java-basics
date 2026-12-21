package org.example.lecture08

interface Notifier {
    fun sandMassage(massage:String)
}

class EmailNotifier : Notifier {
    override fun sandMassage(massage: String) {
        println("Email sent $massage")
    }
}

class SMSNotifier : Notifier {
    override fun sandMassage(massage: String) {
        println("SMS sent $massage")
    }
}

class PushNotifier : Notifier {
    override fun sandMassage(massage: String) {
        println("Push sent $massage")
    }
}

class NotificationService(private val notifier: Notifier) {
    fun notifySender(massage: String) {
        notifier.sandMassage(massage)
    }
}
