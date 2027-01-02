public interface ExpenseHandler {

    ExpenseHandler setNext(ExpenseHandler next);

    void handle(ExpenseRequest request);
}
