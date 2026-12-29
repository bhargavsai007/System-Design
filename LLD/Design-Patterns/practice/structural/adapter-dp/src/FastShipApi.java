class FastShipApi {

    int quoteInPaise(int grams) { return grams * 5; }

    String createShipment(int grams, String address) { return "FS-" + grams; }
}