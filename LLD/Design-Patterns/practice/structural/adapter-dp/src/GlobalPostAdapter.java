public class GlobalPostAdapter implements ShippingProvider{

    private final GlobalPostClient globalPostClient;
    private final double KG_TO_POUNDS = 2.20462;


    public GlobalPostAdapter(GlobalPostClient globalPostClient) {
        this.globalPostClient = globalPostClient;
    }

    @Override
    public double getCost(double weightKg) {
        return globalPostClient.priceInRupees(weightKg * KG_TO_POUNDS); // convert kg to pounds
    }

    @Override
    public String ship(String address, double weightKg) {

        double pounds = weightKg * KG_TO_POUNDS;
        boolean isPossible = globalPostClient.book(address, pounds); // convert kg to pounds

        if(!isPossible){
            throw new IllegalStateException("Weight exceeds the maximum limit for GlobalPost shipping of 44 pounds. You provided: " + pounds + " pounds.");
        }

        return globalPostClient.getLastTrackingCode();
    }
}
