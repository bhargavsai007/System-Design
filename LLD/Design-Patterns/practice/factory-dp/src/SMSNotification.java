public class SMSNotification implements Notification {

    @Override
    public void send(String to, String message) {

        if(message.length() > 160) {
            throw new IllegalArgumentException("SMS message cannot exceed 160 characters.");
        }

        System.out.println("Sending SMS to " + to + ": " + message);
    }


    @Override
    public Notification clone() {
        return new SMSNotification();
    }
}
