class PaymentService {
    boolean charge(String user, int amount) { return amount <= 1000; } // false = declined

    public boolean refund(String user, int price) {

        return price<=1000;
    }
}