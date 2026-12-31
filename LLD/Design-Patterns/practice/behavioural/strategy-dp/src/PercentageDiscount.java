public class PercentageDiscount implements DiscountStrategy{

    private final int percent;

    public PercentageDiscount(int percent) {

        if(percent<0 || percent>100)
            throw new IllegalArgumentException("Percentage must be in range 0 to 100");

        this.percent = percent;
    }

    @Override
    public int discountFor(int total) {
        return (total*percent)/100;
    }
}
