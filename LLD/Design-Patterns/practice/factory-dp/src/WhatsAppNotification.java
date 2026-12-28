public class WhatsAppNotification implements Notification {

    @Override
    public void send(String to, String message) {
        System.out.println("Sending WhatsApp notification to " + to + ": " + message);
    }

    @Override
    public Notification clone() {
        return new WhatsAppNotification();
    }
}
