public class OneTimeAlert implements StockObserver{

    private final StockSubject stockSubject;

    public OneTimeAlert(StockSubject stockSubject) {
        this.stockSubject = stockSubject;
    }

    @Override
    public void onPriceChange(String symbol, int oldPrice, int newPrice) {
        System.out.println("One-time alert for " + symbol + ": Price changed from " + oldPrice + " to " + newPrice);
        stockSubject.removeObserver(this);
    }
}
