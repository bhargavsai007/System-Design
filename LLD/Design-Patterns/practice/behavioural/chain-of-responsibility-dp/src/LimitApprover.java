public class LimitApprover extends BaseExpenseHandler{

    private final String title;
    private final int limit;

    public LimitApprover(String title, int limit) {

        if(limit<=0)
            throw new IllegalArgumentException("Limit must be greater than 0");

        this.title = title;
        this.limit = limit;
    }

    @Override
    public void handle(ExpenseRequest request) {

        if(request.getAmount()<=limit){
            System.out.println(title+" approved "+ request.getAmount()+" for "+request.getEmployee());
        }else{

            System.out.println(title+" passes on "+request.getAmount());
            passToNext(request);
        }
    }
}
