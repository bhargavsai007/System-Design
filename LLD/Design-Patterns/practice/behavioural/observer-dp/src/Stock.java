import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Stock implements StockSubject{

    private final String symbol;
    private int price;
    private final List<StockObserver> stockObservers;

    public Stock(String symbol, int price) {
        this.symbol = symbol;
        this.price = price;

//        this.stockObservers = new ArrayList<>();
        this.stockObservers = new CopyOnWriteArrayList<>(); // Thread-safe list to avoid ConcurrentModificationException during iteration
    }

    @Override
    public void addObserver(StockObserver observer) {

        if(observer==null)
            throw new IllegalArgumentException("Observer cannot be null");

        if(!stockObservers.contains(observer))
            stockObservers.add(observer);
    }

    @Override
    public void removeObserver(StockObserver observer) {

        if(observer==null)
            throw new IllegalArgumentException("Observer cannot be null");

        stockObservers.remove(observer);
    }

    private void notifyObservers(int oldPrice, int newPrice) {

        for (StockObserver observer : stockObservers) {
            try {
                observer.onPriceChange(symbol, oldPrice, newPrice);
            }catch (Exception e){
                System.out.println("Error notifying observer: " + e.getMessage());
            }
        }
    }

    @Override
    public void setPrice(int price) {
        int oldPrice = this.price;
        this.price = price;

        if(oldPrice != price)
            notifyObservers(oldPrice, price);
    }
}
