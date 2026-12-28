public class IndiaTaxCalculator implements TaxCalculator {

    @Override
    public double taxOn(double amount) {
        return amount * 0.18; // 18% GST for India
    }
}
