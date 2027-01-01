public class VendingMachine {

    private int price;
    private int stock;
    private int balance;
    private VendingState currentState;

    public VendingMachine(int price, int stock) {

        if(price<=0 || stock<0){
            throw new IllegalArgumentException("Price must be greater than 0 and stock cannot be negative.");
        }

        this.price = price;
        this.stock = stock;
        balance = 0;

        currentState = stock>0 ? new IdleState(this) : new SoldOutState(this);
    }

    public void insertMoney(int amount) {

        if(amount <= 0){
            throw new IllegalArgumentException("Amount must be greater than 0.");
        }
        currentState.insertMoney(amount);
    }

    public void selectProduct() {
        currentState.selectProduct();
    }

    public void refund() {
        currentState.refund();
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public void deductStock(){
        if(stock>0){
            stock--;
        }
    }

    public int getBalance() {
        return balance;
    }

    public void addBalance(int amount) {
        this.balance+= amount;

        System.out.println("Inserted "+amount+", balance "+balance);
    }

    public VendingState getCurrentState() {
        return currentState;
    }

    public void setCurrentState(VendingState currentState) {
        this.currentState = currentState;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    public void addStock(int count) {
        if(count <= 0){
            throw new IllegalArgumentException("Count must be greater than 0.");
        }
        this.stock += count;
    }

    public void restock(int count) {
        currentState.restock(count);
    }


}
