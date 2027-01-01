public interface VendingState {

    void insertMoney(int amount);

    void selectProduct();

    void refund();

    void restock(int count);
}
