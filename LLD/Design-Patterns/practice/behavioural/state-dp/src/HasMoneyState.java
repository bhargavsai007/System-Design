public class HasMoneyState implements VendingState{

    private final VendingMachine context;

    public HasMoneyState(VendingMachine context) {
        this.context = context;
    }

    @Override
    public void insertMoney(int amount) {

        context.addBalance(amount);
    }

    @Override
    public void selectProduct() {

        if(context.getBalance()<context.getPrice()){
            System.out.println("Need "+(context.getPrice()-context.getBalance())+" more");
        }
        else{
            context.deductStock();
            System.out.println("Dispensed. Change: "+(context.getBalance()-context.getPrice()));
            context.setBalance(0);
            if(context.getStock()>0)
                context.setCurrentState(new IdleState(context));
            else
                context.setCurrentState(new SoldOutState(context));
        }
    }

    @Override
    public void refund() {

        System.out.println("Refunded "+context.getBalance());
        context.setBalance(0);
        context.setCurrentState(new IdleState(context));
    }

    @Override
    public void restock(int count) {
        context.addStock(count);
    }
}
