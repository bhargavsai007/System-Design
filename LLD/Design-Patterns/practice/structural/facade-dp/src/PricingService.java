class PricingService {
    int getPrice(String seat) { return seat.startsWith("A") ? 1500 : 250; }
}
