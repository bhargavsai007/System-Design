import java.util.List;

public class ObserverMain {

    public static void main(String[] args) {

        Stock stock = new Stock("TCS", 100);

        PriceDisplay priceDisplay = new PriceDisplay();
        PriceAlert priceAlert = new PriceAlert(120);
        PriceHistory priceHistory = new PriceHistory();
        OneTimeAlert oneTimeAlert = new OneTimeAlert(stock);


        stock.addObserver(oneTimeAlert);
        stock.addObserver(priceDisplay);
        stock.addObserver(priceAlert);
        stock.addObserver(priceHistory);


        stock.setPrice(110);

        stock.setPrice(110);

        stock.setPrice(125);
        stock.setPrice(130);

        stock.removeObserver(priceDisplay);
        stock.setPrice(115);

        stock.setPrice(121);

        List<Integer> history = priceHistory.getPrices();
        System.out.println(history);
    }
}
