/**
 * <h2>Adapter Design Pattern (Structural)</h2>
 *
 * Converts the interface of an existing class into the interface the client expects, so classes
 * with incompatible interfaces can work together.
 *
 * <p><b>Participants in this example:</b>
 * <ul>
 *   <li><b>Client:</b> {@link OrderService}</li>
 *   <li><b>Target</b> (interface the client expects): {@link ShippingProvider}</li>
 *   <li><b>Adaptees</b> (existing classes we can't change): {@link FastShipApi},
 *       {@link GlobalPostClient}</li>
 *   <li><b>Adapters:</b> {@link FastShipAdapter}, {@link GlobalPostAdapter}</li>
 * </ul>
 *
 * <p><b>What the adapters translate:</b>
 * <ul>
 *   <li><b>FastShip:</b> kg to grams, paise to rupees, and the parameter order</li>
 *   <li><b>GlobalPost:</b> kg to pounds, and a {@code false} booking result to an exception</li>
 * </ul>
 *
 * <p><b>When to use:</b> you want to use a third-party or legacy class, but its interface doesn't
 * match the one your code uses.
 *
 * <p><b>Pros:</b> the client and the adaptee both stay unchanged, and a new provider only needs a
 * new adapter.
 * <br><b>Cons:</b> an extra class for each adaptee.
 *
 * <p><b>Adapter vs Facade:</b> an adapter changes an interface to match an expected one, while a
 * facade creates a new, simpler interface over many classes.
 */
public class AdapterMain {

    public static void main(String[] args) {

        OrderService fastShipOrderService = new OrderService(new FastShipAdapter(new FastShipApi()));

        OrderService globalPostOrderService = new OrderService(new GlobalPostAdapter(new GlobalPostClient()));

        fastShipOrderService.calculateShippingCost("Pune", 2);

        globalPostOrderService.calculateShippingCost("Pune", 2);

        fastShipOrderService.calculateShippingCost("Pune", 2.01);

        try{
            globalPostOrderService.calculateShippingCost("Pune", 25);
        }
        catch (IllegalStateException e){
            System.out.println(e.getMessage());
        }


    }
}
