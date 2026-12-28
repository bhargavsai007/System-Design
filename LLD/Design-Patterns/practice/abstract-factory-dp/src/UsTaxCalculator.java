public class UsTaxCalculator implements TaxCalculator {

    @Override
    public double taxOn(double amount) {
        return amount * 0.08; // 8% sales tax for the US
    }
}
