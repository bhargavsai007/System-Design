public class AbstractFactoryMain {

    public static void main(String[] args) {

        new Checkout(RegionFactoryProvider.forRegion("IN")).placeOrder(1000);
        // Paid INR 1180.00 via UPI

        new Checkout(RegionFactoryProvider.forRegion("us")).placeOrder(1000);
        // Paid USD 1080.00 via Card


        try {
            new Checkout(RegionFactoryProvider.forRegion("eu")).placeOrder(1000);
        }
        catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

    }
}
