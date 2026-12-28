public interface RegionFactory {

    TaxCalculator createTaxCalculator();

    PaymentProcessor createPaymentProcessor();
}
