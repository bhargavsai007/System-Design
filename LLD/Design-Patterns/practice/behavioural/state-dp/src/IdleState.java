public class IdleState implements VendingState{

    private final VendingMachine context;

    public IdleState(VendingMachine context) {
        this.context = context;
    }

    @Override
    public void insertMoney(int amount) {

        context.addBalance(amount);
        context.setCurrentState(new HasMoneyState(context));
    }

    @Override
    public void selectProduct() {
        System.out.println("Insert money first");
    }

    @Override
    public void refund() {
        System.out.println("Nothing to refund");
    }

    @Override
    public void restock(int count) {
        context.addStock(count);
    }
}
