public class IndiaFactory implements RegionFactory {

    @Override
    public PaymentProcessor createPaymentProcessor() {
        return new UpiPaymentProcessor();
    }

    @Override
    public TaxCalculator createTaxCalculator() {
        return new IndiaTaxCalculator();
    }
}
