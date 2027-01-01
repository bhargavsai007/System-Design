public class PriceAlert implements StockObserver{


    private final int target;

    public PriceAlert(int target) {
        this.target = target;
    }

    @Override
    public void onPriceChange(String symbol, int oldPrice, int newPrice) {

        if(oldPrice<target && newPrice>=target){
            System.out.println("ALERT: " + symbol + " reached " + newPrice);
        }
    }

}
