public abstract class BaseExpenseHandler implements ExpenseHandler{

    private ExpenseHandler next;

    @Override
    public ExpenseHandler setNext(ExpenseHandler next) {

        if(next==null){
            throw new IllegalArgumentException("Next handler cannot be null");
        }

        this.next = next;
        return this.next;
    }

    protected void passToNext(ExpenseRequest request){

        if(next==null){
            System.out.println("Rejected: nobody can approve "+request.getAmount());
        }else{
            next.handle(request);
        }
    }
}
