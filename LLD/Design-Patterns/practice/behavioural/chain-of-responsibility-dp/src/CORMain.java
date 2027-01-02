/**
 * <h2>Chain of Responsibility Design Pattern (Behavioural)</h2>
 *
 * Passes a request along a chain of handlers, where each handler either deals with it or passes it
 * to the next one. The sender doesn't know which handler will deal with it.
 *
 * <p><b>Participants in this example:</b>
 * <ul>
 *   <li><b>Client:</b> {@link CORMain}, which builds the chain and sends requests</li>
 *   <li><b>Request:</b> {@link ExpenseRequest}</li>
 *   <li><b>Handler</b> (common interface): {@link ExpenseHandler}</li>
 *   <li><b>Base handler:</b> {@link BaseExpenseHandler}, which holds the next handler</li>
 *   <li><b>Concrete handlers:</b> {@link ReceiptCheck}, {@link DuplicateCheck},
 *       {@link LimitApprover}</li>
 * </ul>
 *
 * <p><b>Flow:</b>
 * <pre>
 * ReceiptCheck -&gt; DuplicateCheck -&gt; Team Lead -&gt; Manager -&gt; Director -&gt; rejected
 * </pre>
 * The two checks can stop a request early. Each approver approves it if it is within their limit,
 * or passes it on.
 *
 * <p><b>When to use:</b> several handlers could deal with a request, and you want to add, remove or
 * reorder them without changing the sender. Servlet filters are a common real example.
 *
 * <p><b>Pros:</b> the sender and the handlers are loosely coupled, and each handler has one job.
 * <br><b>Cons:</b> a request can reach the end unhandled, and a long chain is harder to debug.
 *
 * <p><b>Chain of Responsibility vs Decorator:</b> both link objects together. A handler can stop the
 * request, while a decorator normally adds behaviour and always calls the object it wraps.
 */
public class CORMain {

    public static void main(String[] args) {

        BaseExpenseHandler receiptCheckHandler = new ReceiptCheck();
        BaseExpenseHandler duplicateCheckHandler = new DuplicateCheck();


        BaseExpenseHandler teamLead = new LimitApprover("Team Lead", 5000);

        receiptCheckHandler.setNext(duplicateCheckHandler);

        duplicateCheckHandler.setNext(teamLead);

        BaseExpenseHandler manager = new LimitApprover("Manager", 25000);
        teamLead.setNext(manager);

        BaseExpenseHandler director = new LimitApprover("Director", 100000);
        manager.setNext(director);

        ExpenseRequest asha = new ExpenseRequest("Asha", 300, false);
        ExpenseRequest ravi = new ExpenseRequest("Ravi", 800, false);
        ExpenseRequest ravi2 = new ExpenseRequest("Ravi", 5000, true);
        ExpenseRequest meera = new ExpenseRequest("Meera", 12000, true);
        ExpenseRequest kiran = new ExpenseRequest("Kiran", 150000, true);

        BaseExpenseHandler teamLead2 = new LimitApprover("Team Lead", 5000);
        BaseExpenseHandler director2 = new LimitApprover("Director", 100000);

        teamLead2.setNext(director2);



        receiptCheckHandler.handle(asha);
        receiptCheckHandler.handle(ravi);
        receiptCheckHandler.handle(ravi2);
        receiptCheckHandler.handle(meera);
        receiptCheckHandler.handle(kiran);

        System.out.println("------------------------------");

        teamLead2.handle(meera);

        System.out.println("------------------------------");

        receiptCheckHandler.handle(asha);
        receiptCheckHandler.handle(asha);

    }
}
