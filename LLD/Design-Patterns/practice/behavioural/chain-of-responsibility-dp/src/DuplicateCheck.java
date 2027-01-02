import java.util.HashSet;
import java.util.Set;

public class DuplicateCheck extends BaseExpenseHandler{

    private final Set<String> requests = new HashSet<>();

    @Override
    public void handle(ExpenseRequest request) {

        String key = request.getEmployee()+"#"+request.getAmount();

        if(requests.contains(key)){
            System.out.println("Rejected: duplicate expense of "+request.getAmount()+" for "+request.getEmployee());
            return;
        }

        requests.add(key);
        passToNext(request);
    }

}
