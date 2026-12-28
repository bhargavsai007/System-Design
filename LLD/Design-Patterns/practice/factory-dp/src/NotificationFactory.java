import java.util.HashMap;
import java.util.Map;

public class NotificationFactory {

    private final Map<String, Notification> notificationMap;

    public NotificationFactory() {
        this.notificationMap = new HashMap<>(
                Map.of(
                "EMAIL", new EmailNotification(),
                "SMS", new SMSNotification(),
                "PUSH", new PushNotification()
        ));
    }

    public void registerNotification(String channel, Notification notification) {
        if(channel == null || channel.isEmpty())
            throw new IllegalArgumentException("Channel cannot be null or empty");
        if(notification == null)
            throw new IllegalArgumentException("Notification cannot be null");
        notificationMap.put(channel.toUpperCase(), notification);
    }

    public Notification create(String channel){
        if(channel == null || channel.isEmpty())
            throw new IllegalArgumentException("Channel cannot be null or empty");

        if(notificationMap.containsKey(channel.toUpperCase())) {
            return notificationMap.get(channel.toUpperCase()).clone();
        }

        throw new IllegalArgumentException("Unknown channel " + channel);
    }

}
