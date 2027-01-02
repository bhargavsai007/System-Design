public class ReceiptCheck extends BaseExpenseHandler{

    @Override
    public void handle(ExpenseRequest request) {

        if(request.getAmount()>500 && !request.isHasReceipt())
            System.out.println("Rejected: receipt missing for "+request.getAmount());
        else{
            passToNext(request);
        }
    }
}
