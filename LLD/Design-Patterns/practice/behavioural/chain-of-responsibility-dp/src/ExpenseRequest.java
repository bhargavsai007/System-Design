public class ExpenseRequest {

    private final String employee;
    private final int amount;
    private final boolean hasReceipt;

    public ExpenseRequest(String employee, int amount, boolean hasReceipt) {

        if(amount<=0)
            throw new IllegalArgumentException("Amount must be greater than 0");

        this.employee = employee;
        this.amount = amount;
        this.hasReceipt = hasReceipt;
    }

    public String getEmployee() {
        return employee;
    }

    public int getAmount() {
        return amount;
    }

    public boolean isHasReceipt() {
        return hasReceipt;
    }
}
