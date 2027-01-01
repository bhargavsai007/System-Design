public interface StockSubject {

    void addObserver(StockObserver observer);

    void removeObserver(StockObserver observer);

    void setPrice(int price);

}
