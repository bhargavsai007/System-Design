public class PushNotification implements Notification {

    @Override
    public void send(String to, String message) {
        System.out.println("Sending push notification to " + to + ": " + message);
    }

    @Override
    public Notification clone() {
        return new PushNotification();
    }
}
