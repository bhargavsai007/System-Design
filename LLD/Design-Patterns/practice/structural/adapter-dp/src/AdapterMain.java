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
