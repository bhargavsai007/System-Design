/**
 * <h2>State Design Pattern (Behavioural)</h2>
 *
 * Lets an object change its behaviour when its internal state changes, by moving the behaviour of
 * each state into its own class.
 *
 * <p><b>Participants in this example:</b>
 * <ul>
 *   <li><b>Client:</b> {@link StateMain}</li>
 *   <li><b>Context:</b> {@link VendingMachine}, which passes each action to its current state</li>
 *   <li><b>State</b> (common interface): {@link VendingState}</li>
 *   <li><b>Concrete states:</b> {@link IdleState}, {@link HasMoneyState}, {@link SoldOutState}</li>
 * </ul>
 *
 * <p><b>Transitions:</b>
 * <pre>
 * Idle      -- insertMoney -----------------&gt; HasMoney
 * HasMoney  -- refund ----------------------&gt; Idle
 * HasMoney  -- selectProduct, stock left ---&gt; Idle
 * HasMoney  -- selectProduct, last item ----&gt; SoldOut
 * SoldOut   -- restock ---------------------&gt; Idle
 * </pre>
 *
 * <p><b>When to use:</b> the same action behaves differently in each state, and the code is filling
 * up with {@code if/else} or {@code switch} checks on that state.
 *
 * <p><b>Pros:</b> each state's rules stay in one class, and a new state needs few changes to the
 * existing ones.
 * <br><b>Cons:</b> more classes, and states that set the next state depend on each other.
 *
 * <p><b>State vs Strategy:</b> the structure is almost the same. In State, the object moves between
 * states by itself as it is used. In Strategy, the client usually picks the algorithm, and the
 * strategies don't know about each other.
 */
public class StateMain {

    public static void main(String[] args) {


        /*

        selectProduct()	  Insert money first
        insertMoney(10)	  Inserted 10, balance 10
        selectProduct()	  Need 10 more
        insertMoney(15)	  Inserted 15, balance 25
        selectProduct()	  Dispensed. Change: 5
        refund()	      Nothing to refund

        insertMoney(10)	  Inserted 10, balance 10
        refund()	      Refunded 10
        insertMoney(20)	  Inserted 20, balance 20
        selectProduct()	  Dispensed. Change: 0
        insertMoney(10)	 Sold out, returning 10
        selectProduct() Sold out
         */

        VendingMachine vendingMachine = new VendingMachine(20, 2);


        vendingMachine.selectProduct();
        vendingMachine.insertMoney(10);

        vendingMachine.selectProduct();
        vendingMachine.insertMoney(15);

        vendingMachine.selectProduct();
        vendingMachine.refund();

        vendingMachine.insertMoney(10);
        vendingMachine.refund();

        vendingMachine.insertMoney(20);
        vendingMachine.selectProduct();

        vendingMachine.insertMoney(10);
        vendingMachine.selectProduct();

    }
}
