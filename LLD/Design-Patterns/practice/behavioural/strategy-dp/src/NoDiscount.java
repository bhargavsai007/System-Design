public class NoDiscount implements DiscountStrategy{

    @Override
    public int discountFor(int total) {
        return 0;
    }

}
