public interface Notification extends ProtoType<Notification> {

    void send(String to, String message);
}
