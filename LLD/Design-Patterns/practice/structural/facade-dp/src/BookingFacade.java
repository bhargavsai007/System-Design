public class BookingFacade {

    private final SeatService seatService;
    private final PricingService pricingService;
    private final PaymentService paymentService;
    private final TicketService ticketService;
    private final NotificationService notificationService;

    public BookingFacade(SeatService seatService,
                         PricingService pricingService,
                         PaymentService paymentService,
                         TicketService ticketService,
                         NotificationService notificationService) {

        this.seatService = seatService;
        this.pricingService = pricingService;
        this.paymentService = paymentService;
        this.ticketService = ticketService;
        this.notificationService = notificationService;
    }


    public String bookTicket(String user, String show, String seat){

        boolean seatBooked = seatService.lock(show, seat);

        if(!seatBooked){
            throw new IllegalStateException("exception, seat taken");
        }

        int price = pricingService.getPrice(seat);
        boolean charged = paymentService.charge(user, price);

        if(!charged){
            seatService.release(show, seat);
            throw new IllegalStateException("exception, payment declined");
        }

        String ticket = ticketService.generate(show, seat);

        try{
            notificationService.send(user, ticket);
        } catch (RuntimeException e){
            System.out.println("exception, notification failed but ticket booked");
        }

        return ticket;
    }

    public String cancelTicket(String user, String show, String seat){

        if(seatService.isAvailable(show, seat)){
            throw new IllegalStateException("exception, seat not booked");
        }

        seatService.release(show, seat);

        int price = pricingService.getPrice(seat);
        boolean refunded = paymentService.refund(user, price);

        if(!refunded){
            seatService.lock(show, seat);
            throw new IllegalStateException("exception, refund declined");
        }

        try{
            notificationService.send(user, "Your ticket for " + show + " at seat " + seat + " has been cancelled.");
        } catch (RuntimeException e){
            System.out.println("exception, notification failed but ticket cancelled");
        }

        return "Ticket for " + show + " at seat " + seat + " has been cancelled.";
    }

}
