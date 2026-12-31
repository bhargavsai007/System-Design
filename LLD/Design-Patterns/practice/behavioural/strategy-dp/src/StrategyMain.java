

/*

None	1000	1000
10%	1000	900
Flat 150, min 500	1000	850
Flat 150, min 500	400	400
Flat 500, min 0	300	0
 */



public class StrategyMain {


    public static void main(String[] args) {

        Checkout checkout = new Checkout(new NoDiscount());

        System.out.println(checkout.finalAmount(1000));

        checkout.setDiscount(new PercentageDiscount(10));
        System.out.println(checkout.finalAmount(1000));

        checkout.setDiscount(new FlatDiscount(150, 500));
        System.out.println(checkout.finalAmount(1000));

        System.out.println(checkout.finalAmount(400));

        checkout.setDiscount(new FlatDiscount(500, 0));
        System.out.println(checkout.finalAmount(300));

        try{

            checkout.setDiscount(null);
        }catch (IllegalArgumentException exception){
            System.out.println(exception.getMessage());
        }

    }


}
