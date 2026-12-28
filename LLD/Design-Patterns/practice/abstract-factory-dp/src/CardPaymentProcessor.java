public class CardPaymentProcessor implements PaymentProcessor {

    @Override
    public void pay(double total) {

        // Paid USD 1080.00 via Card
        System.out.printf("Paid USD %.2f via Card%n", total);
    }
}
