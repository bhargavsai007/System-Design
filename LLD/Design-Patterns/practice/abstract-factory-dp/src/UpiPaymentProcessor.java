public class UpiPaymentProcessor implements PaymentProcessor {

    @Override
    public void pay(double total) {

        // Paid INR 1180.00 via UPI
        System.out.printf("Paid INR %.2f via UPI%n", total);
    }
}
