public class Checkout {

    private DiscountStrategy discountStrategy;

    public Checkout(DiscountStrategy discountStrategy) {

        if(discountStrategy==null)
            throw new IllegalArgumentException("DiscountStrategy can't be NULL");

        this.discountStrategy = discountStrategy;
    }

    public void setDiscount(DiscountStrategy discountStrategy){

        if(discountStrategy==null)
            throw new IllegalArgumentException("DiscountStrategy can't be NULL");

        this.discountStrategy = discountStrategy;
    }

    public int finalAmount(int total){

        return Math.max(total-discountStrategy.discountFor(total), 0);
    }

}
