class GlobalPostClient {

    private String lastCode;

    double priceInRupees(double pounds) { return pounds * 40; }

    boolean book(String address, double pounds) {
        if (pounds > 44) return false; // too heavy
        lastCode = "GP-" + address.length();
        return true;
    }

    String getLastTrackingCode() { return lastCode; }
    
}