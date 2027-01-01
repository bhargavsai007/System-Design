public class SoldOutState implements VendingState{

    private final VendingMachine context;

    public SoldOutState(VendingMachine context) {
        this.context = context;
    }

    @Override
    public void insertMoney(int amount) {

        System.out.println("Sold out, returning " +amount);
    }

    @Override
    public void selectProduct() {

        System.out.println("Sold out");
    }

    @Override
    public void refund() {

        System.out.println("Nothing to refund");
    }

    @Override
    public void restock(int count) {
        context.addStock(count);
        context.setCurrentState(new IdleState(context));
    }
}
