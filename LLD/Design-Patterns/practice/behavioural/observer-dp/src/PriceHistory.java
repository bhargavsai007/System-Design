import java.util.ArrayList;
import java.util.List;

public class PriceHistory implements StockObserver {

    private List<Integer> priceHistory;

    public PriceHistory() {
        this.priceHistory = new ArrayList<>();
    }

    @Override
    public void onPriceChange(String symbol, int oldPrice, int newPrice) {
        priceHistory.add(newPrice);
    }

    public List<Integer> getPrices() {
        return priceHistory;
    }
}
