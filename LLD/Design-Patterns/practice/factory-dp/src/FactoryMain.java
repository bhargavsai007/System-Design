public class FactoryMain {

    public static void main(String[] args) {

        NotificationFactory notificationFactory = new NotificationFactory();
        notificationFactory.registerNotification("WHATSAPP", new WhatsAppNotification());

        NotificationService service = new NotificationService(notificationFactory);


        service.notifyUser("email", "asha@example.com", "Your order has shipped");
        service.notifyUser("SMS", "+91-5550100", "Your OTP is 4821");
        service.notifyUser("push", "device-42", "You have a new follower");
        service.notifyUser("whatsapp", "+91-5550100", "Your package is out for delivery");

        try {
            service.notifyUser("fax", "12345", "Hello");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());   // e.g. Unknown channel: fax
        }
    }
}
