public class EmailNotification implements Notification {

    @Override
    public void send(String to, String message) {
        System.out.println("Sending email to " + to + ": " + message);
    }

    @Override
    public Notification clone() {
        return new EmailNotification();
    }
}
