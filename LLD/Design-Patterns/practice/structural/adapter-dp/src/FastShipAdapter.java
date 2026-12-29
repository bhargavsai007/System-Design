public class FastShipAdapter implements ShippingProvider{

    private final FastShipApi fastShipApi;

    public FastShipAdapter(FastShipApi fastShipApi) {
        this.fastShipApi = fastShipApi;
    }

    @Override
    public double getCost(double weightKg) {
        return fastShipApi.quoteInPaise((int) Math.round(weightKg*1000))/100.0;
    }

    @Override
    public String ship(String address, double weightKg) {
        return fastShipApi.createShipment((int) Math.round(weightKg*1000), address);
    }
}
