public class FlatDiscount implements DiscountStrategy{

    private final int amount;
    private final int minOrder;

    public FlatDiscount(int amount, int minOrder) {

        if(amount<0 || minOrder<0)
            throw new IllegalArgumentException("Both amount and minOrder must be positive or zero");

        this.amount = amount;
        this.minOrder = minOrder;
    }

    @Override
    public int discountFor(int total) {

        if(total>=minOrder)
            return Math.min(total, amount);

        return 0;
    }
}
