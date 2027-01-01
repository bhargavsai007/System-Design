interface StockObserver {
    void onPriceChange(String symbol, int oldPrice, int newPrice);
}