import employee.Developer
import employee.Manager
import notification.Notification
import notification.NotificationManager
import timer.Timer
import timer.TimerListener
import user.User

fun main() {
//    task74()
//    task75()
//    task76()
//    task77()
    task78()
}

fun task74() {
    val notification1 = Notification(title = "1", "bildiris1")
    val notification2 = Notification(title = "2", "bildiris2")
    NotificationManager.sendNotification(notification1)
    NotificationManager.sendNotification(notification2)

    val allNotifications= NotificationManager.getAllNotifications()
    allNotifications.forEach { notification ->
        println("${notification.title} - ${notification.message}")
    }
    println(allNotifications)
}

fun task75(){
    val timer = Timer()
    timer.start(object : TimerListener{
        override fun onTimeFinish() {
            println("Timer bitdi..")
        }

    })
}

fun task76(){
    val user1 = User("Aysu", "aysu@gmail.com")
    val user2 = User("Aysu2", "aysu@gmail.com")
    val user3 = User("Aysu3", "aysu@gmail.com")
    val user4 = User("Aysu4", "aysu@gmail.com")

    user1.showDetail()
    user4.showDetail()
}

fun task77(){
    val manager = Manager("Aysu", 2000.0)
    val developer = Developer("Aysel", 2000.0)

    manager.showInfo()
    developer.showInfo()
}

fun task78(){
    val user = UserProfile("1234")
    user.login()
    user.changePassword()
}