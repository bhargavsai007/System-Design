public class Checkout {

    private final  RegionFactory regionFactory;
    private final TaxCalculator taxCalculator;
    private final PaymentProcessor paymentProcessor;

    public Checkout(RegionFactory regionFactory) {
        this.regionFactory = regionFactory;
        taxCalculator = regionFactory.createTaxCalculator();
        paymentProcessor = regionFactory.createPaymentProcessor();
    }

    public void placeOrder(double amount){

        double tax = taxCalculator.taxOn(amount);
        double total = amount + tax;

        paymentProcessor.pay(total);
    }
}
