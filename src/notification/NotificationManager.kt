package notification

object NotificationManager {
    private val notifications = mutableListOf<Notification>()

    fun sendNotification(notification: Notification){
        notifications.add(notification)
    }

    fun getAllNotifications(): List<Notification> {
        return notifications
    }
}