
/*
The volatile keyword is a modifier that ensures that an attribute's value is always the same when read from all threads.

Normally the value of an attribute may be written into a thread's local cache and not updated in the main memory for some amount of time.
In this case, other threads will see a different value for the attribute.
The volatile keyword makes sure that threads always update the value of an attribute in main memory.
*/

public class DoubleLockSingleton {

    private final String dbUrl;
    private static volatile DoubleLockSingleton instance = null;

    private DoubleLockSingleton(String dbUrl) {

        this.dbUrl = dbUrl;
        System.out.println("Inside DoubleLockSingleton constructor");
    }

    public static DoubleLockSingleton getInstance(String dbUrl) {

        if(instance==null){

            synchronized (DoubleLockSingleton.class){

                if(instance == null)
                    instance = new DoubleLockSingleton(dbUrl);
            }
        }

        return instance;
    }
}
