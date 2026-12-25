/*

Bill Pugh Singleton Implementation (Initialization-on-demand holder)

The instance is kept in a private static nested class instead of in the Singleton class itself.
Loading Singleton does not initialize the nested class, so no object is created at that point.
The first call to getInstance() initializes the nested class, and that creates the instance.
The JVM guarantees that a class is initialized only once, even when many threads ask for it together.
So we get lazy initialization and thread safety without writing any locking code ourselves.

Benefits over Double-Checked Locking:-
    1. No synchronized block or volatile field is needed, the JVM handles the thread safety.
    2. No null checks, so the code is shorter and easier to read.
    3. Harder to get wrong. Double-checked locking breaks if volatile is forgotten.
    4. Still lazy, the instance is created only when getInstance() is first called.

Cons:-
    1. We can't pass arguments to getInstance() to build the instance.
    2. If the constructor throws an exception, the class can't be initialized again and later calls fail too.
    3. Reflection or serialization can still create a second instance. An enum singleton avoids this.
*/

public class BillPughSingleton {

    private BillPughSingleton(){
        System.out.println("Inside BillPughSingleton constructor");
    }

    private static class BillPughSingletonHelper {

        private static  final BillPughSingleton INSTANCE = new BillPughSingleton();
    }

    public static BillPughSingleton getInstance(){

        return BillPughSingletonHelper.INSTANCE;
    }
}
