public class PriceDisplay implements StockObserver{

    @Override
    public void onPriceChange(String symbol, int oldPrice, int newPrice) {

//        throw  new RuntimeException("PriceDisplay is not implemented yet");

        System.out.println(symbol + ": " + oldPrice + " -> " + newPrice);
    }
}
