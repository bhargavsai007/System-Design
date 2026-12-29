public class OrderService {

    private final ShippingProvider shippingProvider;

    public OrderService(ShippingProvider shippingProvider) {
        this.shippingProvider = shippingProvider;
    }

    public void calculateShippingCost(String to, double weightKg) {
        System.out.println(shippingProvider.getCost(weightKg));
        System.out.println(shippingProvider.ship(to, weightKg));
    }

}
