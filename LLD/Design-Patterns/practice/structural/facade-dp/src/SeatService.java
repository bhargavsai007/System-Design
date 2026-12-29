import java.util.HashSet;
import java.util.Set;

class SeatService {

    private final Set<String> locked = new HashSet<>();

    boolean lock(String show, String seat) { return locked.add(show + "-" + seat); }

    void release(String show, String seat) { locked.remove(show + "-" + seat); }

    boolean isAvailable(String show, String seat) { return !locked.contains(show + "-" + seat); }

}