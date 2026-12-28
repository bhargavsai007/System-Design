public class UsFactory implements RegionFactory {

    @Override
    public PaymentProcessor createPaymentProcessor() {
        return new CardPaymentProcessor();
    }

    @Override
    public TaxCalculator createTaxCalculator() {
        return new UsTaxCalculator();
    }
}
