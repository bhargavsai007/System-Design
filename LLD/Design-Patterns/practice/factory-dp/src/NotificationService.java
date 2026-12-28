public class NotificationService {

    private NotificationFactory notificationFactory;

    public NotificationService(NotificationFactory notificationFactory) {
        this.notificationFactory = notificationFactory;
    }

    public void notifyUser(String channel, String to, String message) {
        Notification notification = notificationFactory.create(channel);
        notification.send(to, message);
    }

}
