interface ShippingProvider {

    double getCost(double weightKg);             // in rupees

    String ship(String address, double weightKg); // returns a tracking ID
}