/**
 * <h2>Facade Design Pattern (Structural)</h2>
 *
 * Provides one simple interface in front of a complex subsystem, so the client
 * doesn't have to call many classes in the right order.
 *
 * <p><b>Participants in this example:</b>
 * <ul>
 *   <li><b>Client:</b> {@link FacadeMain}</li>
 *   <li><b>Facade:</b> {@link BookingFacade}</li>
 *   <li><b>Subsystem:</b> {@link SeatService}, {@link PricingService}, {@link PaymentService},
 *       {@link TicketService}, {@link NotificationService}</li>
 * </ul>
 *
 * <p><b>Flow:</b> the client calls {@code bookTicket()}, and the facade locks the seat, gets the
 * price, charges the user, generates the ticket and sends the notification. If the payment is
 * declined, it releases the seat.
 *
 * <p><b>When to use:</b> a common task needs several classes to work together, and you want to
 * keep that coordination in one place.
 *
 * <p><b>Pros:</b> simpler client code, and loose coupling between the client and the subsystem.
 * <br><b>Cons:</b> the facade can grow into a "god class" if it takes on too much.
 *
 * <p><b>Note:</b> a facade simplifies access but doesn't block it. The client can still use a
 * subsystem class directly, as {@code main()} does with {@code seatService.isAvailable()}.
 */
public class FacadeMain {

    public static void main(String[] args) {


        SeatService seatService = new SeatService();

        BookingFacade bookingFacade = new BookingFacade(
                seatService,
                new PricingService(),
                new PaymentService(),
                new TicketService(),
                new NotificationService()
        );

        System.out.println(bookingFacade.bookTicket("Asha", "Dune", "B5"));

        try {
            System.out.println(bookingFacade.bookTicket("Ravi", "Dune", "B5"));
        }
        catch (IllegalStateException e){
            System.out.println(e.getMessage());
        }

        try {
            System.out.println(bookingFacade.bookTicket("Ravi", "Dune", "A1"));
        }
        catch (IllegalStateException e){
            System.out.println(e.getMessage());
        }

        System.out.println(seatService.isAvailable("Dune", "A1"));
        System.out.println(bookingFacade.bookTicket("offline", "Dune", "C3"));
    }
}
