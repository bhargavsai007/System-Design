class NotificationService {

    void send(String user, String message) {
        if (user.equals("offline")) throw new RuntimeException("Cannot reach user");
        System.out.println("To " + user + ": " + message);
    }

}